package ui;

import model.LeadTracker;
import model.Sponsor;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

// Represents a panel that displays a simple bar chart of sponsor count per industry
public class IndustryBarChartPanel extends JPanel {
    

    // EFFECTS: initializes chart data from sponsors
    public IndustryBarChartPanel(LeadTracker leadTracker) {
    }

    // EFFECTS: computes how many sponsors are in each industry
    private Map<String, Integer> computeCountOfIndustry(LeadTracker leadTracker) {
        
    }

    // MODIFIES: g
    // EFFECTS: paints the component to draw bars for the bar chart
    @Override
    protected void paintComponent(Graphics g) {
        
    }

    // MODIFIES: g
    // EFFECTS: draws the bar chart with given inputs
    private void drawBars(Graphics g, int panelHeight, int padding, int barWidth, int maxHeight, int maxSponsorCount,
            int x) {
        
    }
}