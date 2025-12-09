package entities;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Car extends Entity {
    public static final int TYPE_PLAYER = 0;
    public static final int TYPE_DECEL_HYBRID = 1; 
    public static final int TYPE_ACCEL_STATIC = 2; 
    private int type;
    private String name;
    private boolean isPlayer;

    private int minWPM;
    private int maxWPM;
    private double speedPerTick;
    private double preciseX;

    public Car(String name, int x, int y, BufferedImage sprite, int type) {
        super(x, y);
        this.name = name;
        this.sprite = sprite;
        this.type = type;
        this.preciseX = x;
        
        this.isPlayer = (type == TYPE_PLAYER);
    }

    public void setSpeedBounds(int min, int max) {
        this.minWPM = min;
        this.maxWPM = max;
    }

    public void setDirectSpeed(double speed) {
        this.speedPerTick = speed;
    }

    public int getType() { 
        return type; 
    }
    public String getName() { 
        return name; 
    }
    public int getMinWPM() { 
        return minWPM; 
    }
    public int getMaxWPM() { 
        return maxWPM; 
    }

    public void updatePlayerPosition(double percent, int trackStart, int trackLength) {
        if (type != TYPE_PLAYER) return;
        int targetX = trackStart + (int) (percent * trackLength);
        this.x = targetX; 
    }
  
    public void reset(int startX) {
        this.x = startX;
        this.preciseX = startX;
    }

    @Override
    public void update() {
        if (type != TYPE_PLAYER) {
            preciseX += speedPerTick;
            this.x = (int) preciseX;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if (sprite != null) {
            g2.drawImage(sprite, x, y, 90, 45, null);
        }
        
        g2.setFont(new Font("Arial", Font.BOLD, 12));
        FontMetrics fm = g2.getFontMetrics();
        
        int textWidth = fm.stringWidth(name);
        int textX = x + (90 - textWidth) / 2;
        int textY = y - 10;

        g2.setColor(Color.BLACK);
        g2.drawString(name, textX + 1, textY + 1);
        g2.drawString(name, textX - 1, textY - 1);
        g2.drawString(name, textX + 1, textY - 1);
        g2.drawString(name, textX - 1, textY + 1);

        if (isPlayer) {
            g2.setColor(Color.GREEN);
            g2.drawString(name, textX, textY);

            int[] triX = {x + 45, x + 40, x + 50};
            int[] triY = {y - 25, y - 35, y - 35};
            
            g2.setColor(Color.YELLOW);
            g2.fillPolygon(triX, triY, 3);
            g2.setColor(Color.BLACK);
            g2.drawPolygon(triX, triY, 3);
        } else {
            g2.setColor(Color.WHITE);
            g2.drawString(name, textX, textY);
        }
    }
}