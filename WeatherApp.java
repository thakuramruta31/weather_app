import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WeatherApp extends JFrame {
    private JTextField cityInput;
    private JLabel locationLabel, tempLabel, conditionLabel, feelsLikeLabel, humidityLabel, windLabel;
    private JPanel forecastPanel;
    private Color primary = new Color(90, 150, 255);
    private Color bgGradientTop = new Color(220, 235, 255);
    private Color bgGradientBottom = new Color(180, 210, 255);

    public WeatherApp() {
        setTitle("🌤 Weather Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);

        // ---- BACKGROUND PANEL ----
        JPanel background = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, bgGradientTop, 0, getHeight(), bgGradientBottom);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        background.setLayout(new BorderLayout(15, 15));
        background.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(background);

        // ---- HEADER ----
        JLabel header = new JLabel("☀️ Weather Dashboard", SwingConstants.CENTER);
        header.setFont(new Font("Poppins", Font.BOLD, 30));
        header.setForeground(new Color(25, 25, 70));
        background.add(header, BorderLayout.NORTH);

        // ---- SEARCH PANEL ----
        JPanel searchPanel = new RoundedPanel(new Color(255, 255, 255, 200), 20);
        searchPanel.setLayout(new BorderLayout(10, 10));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        cityInput = new JTextField();
        cityInput.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        cityInput.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        searchBtn.setBackground(primary);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        searchPanel.add(cityInput, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);

        background.add(searchPanel, BorderLayout.SOUTH);

        // ---- MAIN WEATHER PANEL ----
        JPanel mainPanel = new RoundedPanel(new Color(255, 255, 255, 210), 25);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        locationLabel = createLabel("📍 Location: New York, NY", 20, Font.BOLD);
        tempLabel = createLabel("🌡 Temperature: 72°F", 26, Font.BOLD);
        conditionLabel = createLabel("☁️ Condition: Partly Cloudy", 20, Font.PLAIN);
        feelsLikeLabel = createLabel("😌 Feels Like: 74°F", 18, Font.PLAIN);
        humidityLabel = createLabel("💧 Humidity: 65%", 18, Font.PLAIN);
        windLabel = createLabel("🌬 Wind Speed: 8 mph", 18, Font.PLAIN);

        mainPanel.add(locationLabel);
        mainPanel.add(tempLabel);
        mainPanel.add(conditionLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(feelsLikeLabel);
        mainPanel.add(humidityLabel);
        mainPanel.add(windLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // ---- FORECAST PANEL ----
        forecastPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        forecastPanel.setOpaque(false);
        addForecast("Mon", "☀️", "Sunny", "75° / 62°");
        addForecast("Tue", "☁️", "Cloudy", "78° / 65°");
        addForecast("Wed", "🌧", "Rainy", "70° / 58°");
        addForecast("Thu", "🌤", "Partly Cloudy", "73° / 60°");
        addForecast("Fri", "☀️", "Sunny", "80° / 66°");

        mainPanel.add(new JLabel("📅 5-Day Forecast", SwingConstants.LEFT));
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(forecastPanel);

        background.add(mainPanel, BorderLayout.CENTER);

        // ---- EVENT LISTENER ----
        searchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String city = cityInput.getText().trim();
                if (city.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a city name.", "Error", JOptionPane.WARNING_MESSAGE);
                } else {
                    updateWeather(city);
                }
            }
        });
    }

    // 🔹 Helper: Create styled labels
    private JLabel createLabel(String text, int size, int style) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI Emoji", style, size));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setForeground(new Color(40, 40, 70));
        return label;
    }

    // 🔹 Helper: Add forecast cards
    private void addForecast(String day, String emoji, String condition, String temp) {
        RoundedPanel card = new RoundedPanel(Color.WHITE, 20);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        card.setPreferredSize(new Dimension(120, 120));

        JLabel dayLabel = new JLabel(day, SwingConstants.CENTER);
        dayLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel iconLabel = new JLabel(emoji, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel condLabel = new JLabel(condition, SwingConstants.CENTER);
        condLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        condLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tempLabel = new JLabel(temp, SwingConstants.CENTER);
        tempLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tempLabel.setForeground(primary);
        tempLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(dayLabel);
        card.add(iconLabel);
        card.add(condLabel);
        card.add(tempLabel);

        forecastPanel.add(card);
    }

    // 🔹 Mock function: update weather info
    private void updateWeather(String city) {
        locationLabel.setText("📍 Location: " + city);
        tempLabel.setText("🌡 Temperature: " + (70 + (int) (Math.random() * 10)) + "°F");

        String[] conditions = {"☀️ Sunny", "☁️ Cloudy", "🌧 Rainy", "🌬 Windy", "🌤 Partly Cloudy"};
        String condition = conditions[(int) (Math.random() * conditions.length)];

        conditionLabel.setText("Condition: " + condition);
        feelsLikeLabel.setText("😌 Feels Like: " + (72 + (int) (Math.random() * 5)) + "°F");
        humidityLabel.setText("💧 Humidity: " + (50 + (int) (Math.random() * 20)) + "%");
        windLabel.setText("🌬 Wind Speed: " + (5 + (int) (Math.random() * 10)) + " mph");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WeatherApp().setVisible(true);
        });
    }

    // 🔹 Custom RoundedPanel class for smoother cards
    static class RoundedPanel extends JPanel {
        private Color backgroundColor;
        private int cornerRadius;

        public RoundedPanel(Color bgColor, int radius) {
            super();
            this.backgroundColor = bgColor;
            this.cornerRadius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Dimension arcs = new Dimension(cornerRadius, cornerRadius);
            int width = getWidth();
            int height = getHeight();
            Graphics2D graphics = (Graphics2D) g;
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setColor(backgroundColor);
            graphics.fillRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
            graphics.setColor(new Color(200, 210, 240));
            graphics.drawRoundRect(0, 0, width - 1, height - 1, arcs.width, arcs.height);
        }
    }
}
