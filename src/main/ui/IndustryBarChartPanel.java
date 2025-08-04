package ui;

import model.LeadTracker;
import model.Sponsor;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

// Represents a panel that displays a simple bar chart of sponsor count per industry
public class IndustryBarChartPanel extends JPanel {
    private static final int PADDING = 50; // pixels
    private static final int GAP = 20;  // pixels

    private final Map<String, Integer> industryCounts;

    // EFFECTS: initializes chart data from sponsors
    public IndustryBarChartPanel(LeadTracker leadTracker) {
        this.industryCounts = computeCountOfIndustry(leadTracker);
        setPreferredSize(new Dimension(600, 400));
    }

    // EFFECTS: computes how many sponsors are in each industry
    private Map<String, Integer> computeCountOfIndustry(LeadTracker leadTracker) {
        Map<String, Integer> counts = new HashMap<>();
        for (Sponsor sponsor : leadTracker.getSponsors()) {
            String industry = sponsor.getIndustry();
            counts.put(industry, counts.getOrDefault(industry, 0) + 1);
        }
        return counts;
    }

    // MODIFIES: g
    // EFFECTS: paints the component to draw bars for the bar chart
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (industryCounts.isEmpty()) {
            g.drawString("No data to display", 50, 50);
            return;
        }
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int padding = PADDING;
        int totalBars = industryCounts.size();
        int totalGapWidth = (totalBars - 1) * GAP;
        int availableBarWidth = panelWidth - 5 * padding - totalGapWidth;
        int barWidth = availableBarWidth / totalBars;
        int maxHeight = panelHeight - 5 * padding;

        int maxSponsorCount = industryCounts.values().stream().max(Integer::compare).orElse(1);
        int x = padding;

        drawBars(g, panelHeight, padding, barWidth, maxHeight, maxSponsorCount, x);
    }

    // MODIFIES: g
    // EFFECTS: draws the bar chart with given inputs
    private void drawBars(Graphics g, int panelHeight, int padding, int barWidth, int maxHeight, int maxSponsorCount,
            int x) {
        for (Map.Entry<String, Integer> entry : industryCounts.entrySet()) {
            String industry = entry.getKey();
            int count = entry.getValue();
            int barHeight = (int) ((count / (double) maxSponsorCount) * maxHeight);
            int y = panelHeight - padding - barHeight;

            g.setColor(Color.BLACK);
            g.fillRect(x, y, barWidth, barHeight);
            g.setColor(Color.BLACK);
            // Draw industry label centered under each bar
            int labelWidth = g.getFontMetrics().stringWidth(industry);
            g.drawString(industry, x + (barWidth - labelWidth) / 2, panelHeight - padding + 15);
            // Draw count above each bar centered
            String countStr = String.valueOf(count);
            int countWidth = g.getFontMetrics().stringWidth(countStr);
            g.drawString(countStr, x + (barWidth - countWidth) / 2, y - 5);

            x += barWidth + GAP;
        }
    }
}