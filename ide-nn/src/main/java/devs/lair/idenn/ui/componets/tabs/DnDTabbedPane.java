package devs.lair.idenn.ui.componets.tabs;

import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.*;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.Objects;

public class DnDTabbedPane extends JTabbedPane {
    private static final int LINEWIDTH = 3;
    private static final String NAME = "TabTransferData";
    private static final Color lineColor = new Color(0, 100, 255);

    private final DataFlavor flavor = new DataFlavor(DataFlavor.javaJVMLocalObjectMimeType, NAME);
    private final GhostGlassPane glassPane = new GhostGlassPane();
    private final Rectangle2D lineRect = new Rectangle2D.Double();

    private TabAcceptor acceptor = null;
    private boolean isDrawRect = false;
    private boolean hasGhost = true;

    public DnDTabbedPane() {
        super();
        final DragSourceListener dsl = new DragSourceListener() {
            public void dragEnter(DragSourceDragEvent e) {
                e.getDragSourceContext().setCursor(DragSource.DefaultMoveDrop);
            }

            public void dragExit(DragSourceEvent e) {
                e.getDragSourceContext().setCursor(DragSource.DefaultMoveNoDrop);
                lineRect.setRect(0, 0, 0, 0);
                isDrawRect = false;
                glassPane.setPoint(new Point(-1000, -1000));
                glassPane.repaint();
            }

            public void dragOver(DragSourceDragEvent e) {
                TabTransferData data = getTabTransferData(e);
                if (data == null) {
                    e.getDragSourceContext().setCursor(DragSource.DefaultMoveNoDrop);
                    return;
                }

                e.getDragSourceContext().setCursor(DragSource.DefaultMoveDrop);
            }

            public void dragDropEnd(DragSourceDropEvent e) {
                isDrawRect = false;
                lineRect.setRect(0, 0, 0, 0);

                if (hasGhost()) {
                    glassPane.setVisible(false);
                    glassPane.setImage(null);
                }
            }

            public void dropActionChanged(DragSourceDragEvent e) {
                //no op
            }
        };

        final DragGestureListener dgl = e -> {
            Point tabPt = e.getDragOrigin();
            int dragTabIndex = indexAtLocation(tabPt.x, tabPt.y);
            if (dragTabIndex < 0) {
                return;
            }

            initGlassPane(e.getComponent(), e.getDragOrigin(), dragTabIndex);
            try {
                e.startDrag(DragSource.DefaultMoveDrop,
                        new TabTransferable(dragTabIndex), dsl);
            } catch (InvalidDnDOperationException ignored) {
                //must not happen
            }
        };

        new DropTarget(this, DnDConstants.ACTION_COPY_OR_MOVE, new CDropTargetListener(), true);
        new DragSource().createDefaultDragGestureRecognizer(this, DnDConstants.ACTION_COPY_OR_MOVE, dgl);
        acceptor = (component, index) -> true;
    }

    private TabTransferData getTabTransferData(DragSourceDragEvent event) {
        try {
            return (TabTransferData) event.getDragSourceContext()
                    .getTransferable().getTransferData(flavor);
        } catch (Exception ignored) {
            return null;
        }
    }

    private Point buildGhostLocation(Point aLocation) {
        Point retval = new Point(aLocation);

        //Only top now
        retval.y = 1;
        retval.x -= glassPane.getGhostWidth() / 2;

        return SwingUtilities.convertPoint(this, retval, glassPane);
    }

    public boolean hasGhost() {
        return hasGhost;
    }

    private void initGlassPane(Component c, Point tabPt, int tabIndex) {
        //Point p = (Point) pt.clone();
        getRootPane().setGlassPane(glassPane);
        if (hasGhost()) {
            Rectangle rect = getBoundsAt(tabIndex);
            BufferedImage image = new BufferedImage(c.getWidth(),
                    c.getHeight(), BufferedImage.TYPE_INT_ARGB);
            Graphics g = image.getGraphics();
            c.paint(g);
            image = image.getSubimage(rect.x, rect.y, rect.width, rect.height);
            glassPane.setImage(image);
        } // if

        glassPane.setPoint(buildGhostLocation(tabPt));
        glassPane.setVisible(true);
    }


    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (isDrawRect) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setPaint(lineColor);
            g2.fill(lineRect);
        }
    }

    public interface TabAcceptor {
        boolean isDropAcceptable(DnDTabbedPane component, int index);
    }

    private record TabTransferData(DnDTabbedPane tabbedPane, int tabIndex) {
    }

    private static class GhostGlassPane extends JPanel {

        private final AlphaComposite composite;
        private final Point location = new Point(0, 0);
        private BufferedImage draggingGhost = null;

        public GhostGlassPane() {
            setOpaque(false);
            composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f);
        }

        public void setImage(BufferedImage draggingGhost) {
            this.draggingGhost = draggingGhost;
        }

        public void setPoint(Point location) {
            this.location.x = location.x;
            this.location.y = location.y;
        }

        public int getGhostWidth() {
            if (draggingGhost == null) {
                return 0;
            }

            return draggingGhost.getWidth(this);
        }

        @Override
        public void paintComponent(Graphics g) {
            if (draggingGhost == null) {
                return;
            } // if

            Graphics2D g2 = (Graphics2D) g;
            g2.setComposite(composite);

            g2.drawImage(draggingGhost, (int) location.getX(), (int) location.getY(), null);
        }
    }

    private class TabTransferable implements Transferable {
        private final TabTransferData data;

        public TabTransferable(int tabIndex) {
            data = new TabTransferData(DnDTabbedPane.this, tabIndex);
        }

        public @NotNull Object getTransferData(DataFlavor flavor) {
            return data;
        }

        public DataFlavor[] getTransferDataFlavors() {
            DataFlavor[] f = new DataFlavor[1];
            f[0] = flavor;
            return f;
        }

        public boolean isDataFlavorSupported(DataFlavor flavor) {
            return flavor.getHumanPresentableName().equals(NAME);
        }
    }

    class CDropTargetListener implements DropTargetListener {
        @Override
        public void dragEnter(DropTargetDragEvent e) {
            if (isDragAcceptable(e)) {
                e.acceptDrag(e.getDropAction());
            } else {
                e.rejectDrag();
            }
        }

        @Override
        public void dragExit(DropTargetEvent e) {
            isDrawRect = false;
        }

        @Override
        public void dropActionChanged(DropTargetDragEvent e) {
            //no op
        }

        @Override
        public void dragOver(final DropTargetDragEvent e) {
            TabTransferData data = getTabTransferData(e);

            if (getTabPlacement() == SwingConstants.TOP || getTabPlacement() == SwingConstants.BOTTOM) {
                initTargetLeftRightLine(getTargetTabIndex(e.getLocation()), data);
            }

            repaint();
            if (hasGhost()) {
                glassPane.setPoint(buildGhostLocation(e.getLocation()));
                glassPane.repaint();
            }
        }

        @Override
        public void drop(DropTargetDropEvent event) {
            if (isDropAcceptable(event)) {
                convertTab(Objects.requireNonNull(getTabTransferData(event)),
                        getTargetTabIndex(event.getLocation()));
                event.dropComplete(true);
            } else {
                event.dropComplete(false);
            }

            isDrawRect = false;
            repaint();
        }

        public boolean isDragAcceptable(DropTargetDragEvent e) {
            Transferable t = e.getTransferable();
            if (t == null) {
                return false;
            }

            DataFlavor[] currentFlavor = e.getCurrentDataFlavors();
            if (!t.isDataFlavorSupported(currentFlavor[0])) {
                return false;
            }

            TabTransferData data = getTabTransferData(e);

            if (data != null && DnDTabbedPane.this == data.tabbedPane()
                    && data.tabIndex() >= 0) {
                return true;
            }

            if (data != null && DnDTabbedPane.this != data.tabbedPane() && acceptor != null) {
                return acceptor.isDropAcceptable(data.tabbedPane(), data.tabIndex());
            }

            return false;
        }

        public boolean isDropAcceptable(DropTargetDropEvent e) {
            Transferable t = e.getTransferable();
            if (t == null) {
                return false;
            }

            DataFlavor[] currentFlavor = e.getCurrentDataFlavors();
            if (!t.isDataFlavorSupported(currentFlavor[0])) {
                return false;
            }

            TabTransferData data = getTabTransferData(e);

            if (data != null && DnDTabbedPane.this == data.tabbedPane()
                    && data.tabIndex() >= 0) {
                return true;
            }

            if (data != null && DnDTabbedPane.this != data.tabbedPane() && acceptor != null) {
                return acceptor.isDropAcceptable(data.tabbedPane(), data.tabIndex());
            }

            return false;
        }

        private TabTransferData getTabTransferData(DropTargetDropEvent evet) {
            try {
                return (TabTransferData) evet.getTransferable().getTransferData(flavor);
            } catch (Exception ignored) {
                return null;
            }

        }

        private TabTransferData getTabTransferData(DropTargetDragEvent event) {
            try {
                return (TabTransferData) event.getTransferable().getTransferData(flavor);
            } catch (Exception ignored) {
                return null;
            }

        }

        private int getTargetTabIndex(Point point) {
            if (getTabCount() == 0) {
                return 0;
            }

            for (int i = 0; i < getTabCount(); i++) {
                Rectangle r = getBoundsAt(i);
                r.setRect(r.x - (double) r.width / 2, r.y, r.width, r.height);

                if (r.contains(point)) {
                    return i;
                }
            }

            Rectangle r = getBoundsAt(getTabCount() - 1);
            int x = r.x + r.width / 2;
            r.setRect(x, r.y, (double) getWidth() - x, r.height);

            return r.contains(point) ? getTabCount() : -1;
        }

        private void convertTab(TabTransferData data, int targetIndex) {
            DnDTabbedPane source = data.tabbedPane();

            int sourceIndex = data.tabIndex();
            if (sourceIndex < 0) {
                return;
            }

            Component cmp = source.getComponentAt(sourceIndex);
            Component tabComponentAt = source.getTabComponentAt(sourceIndex);

            if (targetIndex < 0 || sourceIndex == targetIndex) {
                return;
            }

            if (targetIndex == getTabCount()) {
                source.remove(sourceIndex);
                add(cmp);
                setTabComponentAt(indexOfComponent(cmp), tabComponentAt);
                setSelectedIndex(getTabCount() - 1);
            } else if (sourceIndex > targetIndex) {
                source.remove(sourceIndex);
                insertTab("", null, cmp, null, targetIndex);
                setTabComponentAt(targetIndex, tabComponentAt);
                setSelectedIndex(targetIndex);
            } else {
                source.remove(sourceIndex);
                insertTab("", null, cmp, null, targetIndex - 1);
                setTabComponentAt(targetIndex - 1, tabComponentAt);
                setSelectedIndex(targetIndex - 1);
            }
        }

        private void initTargetLeftRightLine(int next, TabTransferData data) {
            if (next < 0) {
                lineRect.setRect(0, 0, 0, 0);
                isDrawRect = false;
                return;
            }

            if (data.tabIndex() == next || next - data.tabIndex() == 1 || getTabCount() == 0) {
                lineRect.setRect(0, 0, 0, 0);
                isDrawRect = false;
            } else if (next == 0) {
                Rectangle rect = getBoundsAt(0);
                lineRect.setRect(-LINEWIDTH / 2.0d, rect.y, LINEWIDTH, rect.height);
                isDrawRect = true;
            } else if (next == getTabCount()) {
                Rectangle rect = getBoundsAt(getTabCount() - 1);
                lineRect.setRect(rect.x + rect.width - LINEWIDTH / 2.0d, rect.y,
                        LINEWIDTH, rect.height);
                isDrawRect = true;
            } else {
                Rectangle rect = getBoundsAt(next - 1);
                lineRect.setRect(rect.x + rect.width - LINEWIDTH / 2.0d, rect.y,
                        LINEWIDTH, rect.height);
                isDrawRect = true;
            }
        }
    }
}
