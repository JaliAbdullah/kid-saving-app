package com.example.kidssavinggoal;

// Import necessary Android libraries
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.text.DecimalFormat;

/**
 * SummaryActivity - Summary Screen for Kids Savings Goal App
 *
 * This activity receives data from MainActivity and displays:
 * - Complete savings plan summary
 * - Calculated total savings
 * - Category-specific motivational message
 *
 * @author [Your Name]
 * @version 1.0
 */
public class SummaryActivity extends AppCompatActivity {

    // UI Component declarations
    private Toolbar toolbar;
    private TextView congratsTextView;        // Personalized greeting
    private TextView nameTextView;            // Child's name display
    private TextView categoryTextView;        // Selected category display
    private TextView weeklyAmountTextView;    // Weekly savings display
    private TextView weeksTextView;           // Duration display
    private TextView totalSavingsTextView;    // Calculated total display
    private TextView motivationTextView;      // Motivational message
    private Button backButton;                // Return to input screen
    private Button doneButton;                // Exit app

    // Data variables - store information received from MainActivity
    private String childName;
    private String savingsCategory;
    private double weeklyAmount;
    private int numberOfWeeks;
    private double totalSavings;

    /**
     * onCreate - Activity initialization
     * Called when the activity is first created
     *
     * @param savedInstanceState Previous state data (if any)
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Link this Java file to the XML layout
        setContentView(R.layout.activity_summary);

        // Initialize everything in logical order
        initializeViews();         // Step 1: Find all UI components
        setupToolbar();            // Step 2: Configure toolbar
        retrieveIntentData();      // Step 3: Get data from MainActivity
        calculateTotalSavings();   // Step 4: Calculate total amount
        displaySummary();          // Step 5: Show all information
        setupButtons();            // Step 6: Make buttons work
    }

    /**
     * initializeViews - Find all UI components from XML
     *
     * Uses findViewById to connect Java variables with XML components
     * IDs must match exactly with those in activity_summary.xml
     */
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);
        congratsTextView = findViewById(R.id.congratsTextView);
        nameTextView = findViewById(R.id.nameTextView);
        categoryTextView = findViewById(R.id.categoryTextView);
        weeklyAmountTextView = findViewById(R.id.weeklyAmountTextView);
        weeksTextView = findViewById(R.id.weeksTextView);
        totalSavingsTextView = findViewById(R.id.totalSavingsTextView);
        motivationTextView = findViewById(R.id.motivationTextView);
        backButton = findViewById(R.id.backButton);
        doneButton = findViewById(R.id.doneButton);
    }

    /**
     * setupToolbar - Configure the top app bar
     *
     * Sets toolbar as action bar and enables back navigation
     */
    private void setupToolbar() {
        setSupportActionBar(toolbar);

        // Enable back button in toolbar (optional but nice feature)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
    }

    /**
     * retrieveIntentData - Get data sent from MainActivity
     *
     * Extracts all data from the Intent that opened this activity
     * Uses the same keys that MainActivity used in putExtra()
     */
    private void retrieveIntentData() {
        // Get the Intent that started this activity
        Intent intent = getIntent();

        /**
         * Extract each piece of data using get methods
         * Keys MUST match exactly with MainActivity's putExtra() keys
         *
         * Provide default values in case data is missing
         * (shouldn't happen if MainActivity works correctly)
         */

        // Get child's name (default to "Friend" if missing)
        childName = intent.getStringExtra("CHILD_NAME");
        if (childName == null || childName.isEmpty()) {
            childName = "Friend";
        }

        // Get savings category (default to "Your Goal" if missing)
        savingsCategory = intent.getStringExtra("SAVINGS_CATEGORY");
        if (savingsCategory == null || savingsCategory.isEmpty()) {
            savingsCategory = "Your Goal";
        }

        // Get numeric values (default to 0 if missing)
        weeklyAmount = intent.getDoubleExtra("WEEKLY_AMOUNT", 0.0);
        numberOfWeeks = intent.getIntExtra("NUMBER_OF_WEEKS", 0);
    }

    /**
     * calculateTotalSavings - Calculate total savings amount
     *
     * Simple calculation: weekly amount × number of weeks
     * Result is stored in totalSavings variable
     */
    private void calculateTotalSavings() {
        totalSavings = weeklyAmount * numberOfWeeks;
    }

    /**
     * displaySummary - Show all information on screen
     *
     * Updates all TextViews with the received and calculated data
     * Formats currency values to always show 2 decimal places
     */
    private void displaySummary() {
        /**
         * DecimalFormat ensures consistent currency display
         * Pattern "0.00" means always show 2 decimal places
         * Example: 5 becomes 5.00, 5.5 becomes 5.50
         */
        DecimalFormat currencyFormat = new DecimalFormat("0.00");

        // Set personalized greeting with child's name
        congratsTextView.setText("Great Job, " + childName + "! 🎉");

        // Display all input information
        nameTextView.setText(childName);
        categoryTextView.setText(savingsCategory);

        // Format and display amounts with RM prefix
        weeklyAmountTextView.setText("RM " + currencyFormat.format(weeklyAmount));

        // Display duration (singular/plural handling)
        if (numberOfWeeks == 1) {
            weeksTextView.setText(numberOfWeeks + " week");
        } else {
            weeksTextView.setText(numberOfWeeks + " weeks");
        }

        // Display calculated total with formatting
        totalSavingsTextView.setText("RM " + currencyFormat.format(totalSavings));

        // Get and display motivational message
        String motivationalMessage = getMotivationalMessage(savingsCategory);
        motivationTextView.setText(motivationalMessage);
    }

    /**
     * getMotivationalMessage - Get category-specific encouragement
     *
     * Returns different motivational messages based on savings category
     * Each message is tailored to the specific goal
     *
     * @param category The savings category selected by user
     * @return Appropriate motivational message string
     */
    private String getMotivationalMessage(String category) {
        /**
         * Use switch statement for clean category checking
         * Each case returns a unique, encouraging message
         */
        switch (category) {
            case "Books":
                return "Excellent choice! Saving for books helps you learn and grow—keep it up! " +
                        "📚 Reading opens up whole new worlds of knowledge and adventure. " +
                        "Your dedication to learning is truly inspiring!";

            case "Toys":
                return "Great planning! Save a little each week and your toy goal will be within reach! " +
                        "🧸 The wait will make getting your toy even more special. " +
                        "You're learning patience and the value of money!";

            case "Movie Tickets":
                return "Nice! Your patience will pay off—soon you'll enjoy your movie treat! " +
                        "🎬 The excitement of going to the movies will be worth the wait. " +
                        "Plus, you'll appreciate it more knowing you saved for it yourself!";

            case "School Supplies":
                return "Well done! Being prepared for school is a smart goal—keep saving! " +
                        "✏️ Having the right supplies helps you do your best in school. " +
                        "Your responsible attitude towards education is wonderful!";

            case "Bicycle / Sports Equipment":
                return "Awesome! Staying active is important—your savings goal is on track! " +
                        "🚴 Exercise keeps you healthy and strong. " +
                        "Your commitment to both saving and staying active is fantastic!";

            default:
                // Fallback message if category doesn't match
                return "Fantastic work! You're building great saving habits that will help you " +
                        "throughout your life. Keep up the excellent effort! 🌟";
        }
    }

    /**
     * setupButtons - Make action buttons functional
     *
     * Sets up click listeners for:
     * - Back button: Returns to input screen
     * - Done button: Exits the app
     */
    private void setupButtons() {
        /**
         * BACK BUTTON
         * Closes this activity and returns to MainActivity
         * This allows users to create another savings plan
         */
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // finish() closes current activity
                // This returns to the previous activity (MainActivity)
                finish();

                // Show friendly message
                Toast.makeText(SummaryActivity.this,
                        "Let's plan another goal! 🎯",
                        Toast.LENGTH_SHORT).show();

                // Optional: Add smooth transition animation
                overridePendingTransition(android.R.anim.slide_in_left,
                        android.R.anim.slide_out_right);
            }
        });

        /**
         * DONE BUTTON
         * Exits the entire app
         * Closes all activities and returns to home screen
         */
        doneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Show success message
                Toast.makeText(SummaryActivity.this,
                        "Good luck with your savings goal! 💪",
                        Toast.LENGTH_LONG).show();

                /**
                 * finishAffinity() closes this activity AND all activities below it
                 * This completely exits the app
                 * User returns to Android home screen
                 */
                finishAffinity();
            }
        });
    }

    /**
     * onSupportNavigateUp - Handle toolbar back button
     *
     * Called when user clicks the back arrow in the toolbar
     * (If we enabled it in setupToolbar)
     *
     * @return true if navigation was handled
     */
    @Override
    public boolean onSupportNavigateUp() {
        // Close this activity when toolbar back is pressed
        onBackPressed();
        return true;
    }

    /**
     * onBackPressed - Handle device back button
     *
     * Called when user presses the device's physical/virtual back button
     * Provides feedback and returns to previous screen
     */
    @Override
    public void onBackPressed() {
        super.onBackPressed();

        // Show message when going back
        Toast.makeText(this,
                "Planning a new goal! 🎯",
                Toast.LENGTH_SHORT).show();
    }

    /**
     * onDestroy - Cleanup when activity is destroyed
     *
     * Called when activity is closing
     * Good place for cleanup code (not needed in this simple app)
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Any cleanup code would go here
        // Examples: close databases, stop services, release resources
    }
}
