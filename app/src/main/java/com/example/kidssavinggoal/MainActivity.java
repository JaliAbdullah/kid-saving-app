package com.example.kidssavinggoal;

// Import required Android libraries
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

/**
 * MainActivity class.
 * This activity collects user input for the savings goal
 * and sends the data to SummaryActivity.
 */
public class MainActivity extends AppCompatActivity {

    // UI components
    private EditText nameEditText;
    private Spinner categorySpinner;
    private EditText weeklyAmountEditText;
    private EditText weeksEditText;
    private Button submitButton;
    private Toolbar toolbar;

    // Categories for savings goal
    private String[] savingsCategories = {
            "Select a category",
            "Books",
            "Toys",
            "Movie Tickets",
            "School Supplies",
            "Bicycle / Sports Equipment"
    };

    /**
     * onCreate method.
     * Initializes the activity and sets up the UI components.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set layout for this activity
        setContentView(R.layout.activity_main);

        initializeViews();
        setupToolbar();
        setupSpinner();
        setupSubmitButton();
    }

    /**
     * Links UI components from the XML layout.
     */
    private void initializeViews() {
        toolbar = findViewById(R.id.toolbar);

        nameEditText = findViewById(R.id.nameEditText);
        categorySpinner = findViewById(R.id.categorySpinner);
        weeklyAmountEditText = findViewById(R.id.weeklyAmountEditText);
        weeksEditText = findViewById(R.id.weeksEditText);

        submitButton = findViewById(R.id.submitButton);
    }

    /**
     * Configures the toolbar for the activity.
     */
    private void setupToolbar() {
        setSupportActionBar(toolbar);

        Toast.makeText(this,
                "Let's start planning your savings goal!",
                Toast.LENGTH_SHORT).show();
    }

    /**
     * Sets up the spinner with savings categories.
     */
    private void setupSpinner() {

        // Create adapter to connect category list with spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                savingsCategories
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        categorySpinner.setAdapter(adapter);
    }

    /**
     * Handles the submit button click event.
     */
    private void setupSubmitButton() {
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Validate user input before proceeding
                if (validateInputs()) {
                    openSummaryActivity();
                }
            }
        });
    }

    /**
     * Validates the user input fields.
     * Returns true if all inputs are valid.
     */
    private boolean validateInputs() {

        String name = nameEditText.getText().toString().trim();
        int selectedCategoryPosition = categorySpinner.getSelectedItemPosition();
        String weeklyAmountStr = weeklyAmountEditText.getText().toString().trim();
        String weeksStr = weeksEditText.getText().toString().trim();

        // Check if name is entered
        if (name.isEmpty()) {
            Toast.makeText(this,
                    "Please enter your name",
                    Toast.LENGTH_SHORT).show();
            nameEditText.requestFocus();
            return false;
        }

        // Check if category is selected
        if (selectedCategoryPosition == 0) {
            Toast.makeText(this,
                    "Please select a category",
                    Toast.LENGTH_SHORT).show();
            return false;
        }

        // Check weekly amount
        if (weeklyAmountStr.isEmpty()) {
            Toast.makeText(this,
                    "Please enter weekly savings amount",
                    Toast.LENGTH_SHORT).show();
            weeklyAmountEditText.requestFocus();
            return false;
        }

        try {
            double weeklyAmount = Double.parseDouble(weeklyAmountStr);

            if (weeklyAmount <= 0) {
                Toast.makeText(this,
                        "Weekly amount must be greater than zero",
                        Toast.LENGTH_SHORT).show();
                weeklyAmountEditText.requestFocus();
                return false;
            }

            if (weeklyAmount > 1000) {
                Toast.makeText(this,
                        "Please enter a smaller amount",
                        Toast.LENGTH_SHORT).show();
                weeklyAmountEditText.requestFocus();
                return false;
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Please enter a valid amount",
                    Toast.LENGTH_SHORT).show();
            weeklyAmountEditText.requestFocus();
            return false;
        }

        // Check number of weeks
        if (weeksStr.isEmpty()) {
            Toast.makeText(this,
                    "Please enter number of weeks",
                    Toast.LENGTH_SHORT).show();
            weeksEditText.requestFocus();
            return false;
        }

        try {
            int weeks = Integer.parseInt(weeksStr);

            if (weeks <= 0) {
                Toast.makeText(this,
                        "Number of weeks must be greater than zero",
                        Toast.LENGTH_SHORT).show();
                weeksEditText.requestFocus();
                return false;
            }

            if (weeks > 104) {
                Toast.makeText(this,
                        "Please enter a smaller number of weeks",
                        Toast.LENGTH_SHORT).show();
                weeksEditText.requestFocus();
                return false;
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Please enter a valid number of weeks",
                    Toast.LENGTH_SHORT).show();
            weeksEditText.requestFocus();
            return false;
        }

        return true;
    }

    /**
     * Opens SummaryActivity and sends the user input data.
     */
    private void openSummaryActivity() {

        String name = nameEditText.getText().toString().trim();
        String category = categorySpinner.getSelectedItem().toString();
        String weeklyAmountStr = weeklyAmountEditText.getText().toString().trim();
        String weeksStr = weeksEditText.getText().toString().trim();

        double weeklyAmount = Double.parseDouble(weeklyAmountStr);
        int weeks = Integer.parseInt(weeksStr);

        // Create intent to open SummaryActivity
        Intent intent = new Intent(this, SummaryActivity.class);

        // Pass data to the next activity
        intent.putExtra("CHILD_NAME", name);
        intent.putExtra("SAVINGS_CATEGORY", category);
        intent.putExtra("WEEKLY_AMOUNT", weeklyAmount);
        intent.putExtra("NUMBER_OF_WEEKS", weeks);

        startActivity(intent);

        // Activity transition animation
        overridePendingTransition(android.R.anim.slide_in_left,
                android.R.anim.slide_out_right);
    }

    /**
     * Called when the activity is destroyed.
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}