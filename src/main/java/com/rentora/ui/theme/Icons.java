package com.rentora.ui.theme;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Vector Swing icons painted cleanly on a 24x24 coordinate grid.
 */
public final class Icons {

    /**
     * Supported icon identifiers used across navigation and components.
     */
    public enum Icon {
        USERS,
        CAR,
        TAG,
        SEARCH,
        LIST,
        PLUS,
        RETURN,
        CHART,
        DOLLAR,
        USER,
        LOGOUT,
        DOWNLOAD,
        CHECK,
        WARN,
        BLOCKED,
        PANEL_LEFT
    }

    private Icons() {
    }

    public static javax.swing.Icon create(Icon icon, Color color) {
        return create(icon, DesignTokens.ICON_SIZE, color, 1.8f);
    }

    public static javax.swing.Icon create(Icon icon, int size, Color color, float strokeWidth) {
        return new VectorIcon(icon, size, color, strokeWidth);
    }

    private static class VectorIcon implements javax.swing.Icon {
        private final Icon icon;
        private final int size;
        private final Color color;
        private final float strokeWidth;

        VectorIcon(Icon icon, int size, Color color, float strokeWidth) {
            this.icon = icon;
            this.size = size;
            this.color = color;
            this.strokeWidth = strokeWidth;
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g2.translate(x, y);
            double scale = size / 24.0;
            g2.scale(scale, scale);
            g2.setColor(color != null ? color : (c != null ? c.getForeground() : DesignTokens.INK));
            g2.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            draw(g2, icon);
            g2.dispose();
        }
    }

    private static void draw(Graphics2D g2, Icon icon) {
        switch (icon) {
            case USERS:
                g2.draw(new Arc2D.Double(2, 15, 12, 10, 0, 180, Arc2D.OPEN));
                g2.draw(new Ellipse2D.Double(5, 3, 8, 8));
                g2.draw(new Arc2D.Double(14, 15.5, 8, 9, 0, 110, Arc2D.OPEN));
                g2.draw(new Arc2D.Double(13, 3.2, 6, 7.6, -70, 140, Arc2D.OPEN));
                break;
            case CAR:
                Path2D car = new Path2D.Double();
                car.moveTo(3, 13);
                car.lineTo(5, 8);
                car.quadTo(5.6, 7, 7, 7);
                car.lineTo(17, 7);
                car.quadTo(18.4, 7, 19, 8);
                car.lineTo(21, 13);
                car.lineTo(21, 17);
                car.lineTo(3, 17);
                car.closePath();
                g2.draw(car);
                g2.draw(new Line2D.Double(3, 13, 21, 13));
                g2.draw(new Line2D.Double(7, 17, 7, 19));
                g2.draw(new Line2D.Double(17, 17, 17, 19));
                break;
            case TAG:
                Path2D tag = new Path2D.Double();
                tag.moveTo(3, 3);
                tag.lineTo(13, 3);
                tag.lineTo(20.6, 10.6);
                tag.quadTo(21.4, 11.4, 20.6, 12.2);
                tag.lineTo(13.4, 19.4);
                tag.quadTo(12.6, 20.2, 11.8, 19.4);
                tag.lineTo(3, 10.6);
                tag.closePath();
                g2.draw(tag);
                g2.fill(new Ellipse2D.Double(6.5, 6.5, 2.2, 2.2));
                break;
            case SEARCH:
                g2.draw(new Ellipse2D.Double(3, 3, 16, 16));
                g2.draw(new Line2D.Double(16.7, 16.7, 21, 21));
                break;
            case LIST:
                g2.draw(new Line2D.Double(8, 6, 21, 6));
                g2.draw(new Line2D.Double(8, 12, 21, 12));
                g2.draw(new Line2D.Double(8, 18, 21, 18));
                g2.fill(new Ellipse2D.Double(2.5, 5, 2, 2));
                g2.fill(new Ellipse2D.Double(2.5, 11, 2, 2));
                g2.fill(new Ellipse2D.Double(2.5, 17, 2, 2));
                break;
            case PLUS:
                g2.draw(new Line2D.Double(12, 5, 12, 19));
                g2.draw(new Line2D.Double(5, 12, 19, 12));
                break;
            case RETURN:
                Path2D arrow = new Path2D.Double();
                arrow.moveTo(9, 14);
                arrow.lineTo(4, 9);
                arrow.lineTo(9, 4);
                g2.draw(arrow);
                Path2D loop = new Path2D.Double();
                loop.moveTo(4, 9);
                loop.lineTo(14, 9);
                loop.curveTo(21, 9, 21, 21, 14, 21);
                loop.lineTo(11, 21);
                g2.draw(loop);
                break;
            case CHART:
                Path2D axes = new Path2D.Double();
                axes.moveTo(3, 3);
                axes.lineTo(3, 21);
                axes.lineTo(21, 21);
                g2.draw(axes);
                Path2D line = new Path2D.Double();
                line.moveTo(7, 15);
                line.lineTo(11, 11);
                line.lineTo(14, 14);
                line.lineTo(19, 8);
                g2.draw(line);
                break;
            case DOLLAR:
                g2.draw(new Line2D.Double(12, 2, 12, 22));
                Path2D s = new Path2D.Double();
                s.moveTo(17, 6);
                s.lineTo(9.5, 6);
                s.curveTo(5, 6, 5, 13, 9.5, 13);
                s.lineTo(14.5, 13);
                s.curveTo(19, 13, 19, 20, 14.5, 20);
                s.lineTo(6, 20);
                g2.draw(s);
                break;
            case USER:
                g2.draw(new Arc2D.Double(4, 15, 16, 10, 0, 180, Arc2D.OPEN));
                g2.draw(new Ellipse2D.Double(8, 3, 8, 8));
                break;
            case LOGOUT:
                Path2D door = new Path2D.Double();
                door.moveTo(9, 21);
                door.lineTo(5, 21);
                door.quadTo(3, 21, 3, 19);
                door.lineTo(3, 5);
                door.quadTo(3, 3, 5, 3);
                door.lineTo(9, 3);
                g2.draw(door);
                Path2D out = new Path2D.Double();
                out.moveTo(16, 17);
                out.lineTo(21, 12);
                out.lineTo(16, 7);
                g2.draw(out);
                g2.draw(new Line2D.Double(21, 12, 9, 12));
                break;
            case DOWNLOAD:
                g2.draw(new Line2D.Double(12, 3, 12, 15));
                Path2D down = new Path2D.Double();
                down.moveTo(7, 10);
                down.lineTo(12, 15);
                down.lineTo(17, 10);
                g2.draw(down);
                g2.draw(new Line2D.Double(5, 21, 19, 21));
                break;
            case CHECK:
                Path2D check = new Path2D.Double();
                check.moveTo(20, 6);
                check.lineTo(9, 17);
                check.lineTo(4, 12);
                g2.draw(check);
                break;
            case WARN:
                Path2D tri = new Path2D.Double();
                tri.moveTo(12, 3);
                tri.lineTo(21.5, 19.5);
                tri.lineTo(2.5, 19.5);
                tri.closePath();
                g2.draw(tri);
                g2.draw(new Line2D.Double(12, 9, 12, 13));
                g2.fill(new Ellipse2D.Double(11, 15.5, 2, 2));
                break;
            case BLOCKED:
                g2.draw(new Ellipse2D.Double(2, 2, 20, 20));
                g2.draw(new Line2D.Double(12, 8, 12, 12));
                g2.fill(new Ellipse2D.Double(11, 15, 2, 2));
                break;
            case PANEL_LEFT:
                g2.draw(new RoundRectangle2D.Double(3, 3, 18, 18, 4, 4));
                g2.draw(new Line2D.Double(9, 3, 9, 21));
                break;
            default:
                break;
        }
    }
}
