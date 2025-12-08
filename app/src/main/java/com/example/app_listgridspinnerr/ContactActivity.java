package com.example.app_listgridspinnerr;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ContactActivity extends AppCompatActivity {

    private TextInputLayout inputLayoutName;
    private TextInputLayout inputLayoutEmail;
    private TextInputLayout inputLayoutSubject;
    private TextInputLayout inputLayoutMessage;
    private TextInputEditText editTextName;
    private TextInputEditText editTextEmail;
    private TextInputEditText editTextSubject;
    private TextInputEditText editTextMessage;
    private MaterialButton buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        MaterialToolbar toolbar = findViewById(R.id.contactToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Initialize views
        inputLayoutName = findViewById(R.id.inputLayoutName);
        inputLayoutEmail = findViewById(R.id.inputLayoutEmail);
        inputLayoutSubject = findViewById(R.id.inputLayoutSubject);
        inputLayoutMessage = findViewById(R.id.inputLayoutMessage);
        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextSubject = findViewById(R.id.editTextSubject);
        editTextMessage = findViewById(R.id.editTextMessage);
        buttonSubmit = findViewById(R.id.buttonSubmit);

        // Set up submit button listener
        buttonSubmit.setOnClickListener(v -> handleSubmit());
    }

    private void handleSubmit() {
        // Clear previous errors
        clearErrors();

        // Get input values
        String name = editTextName.getText() != null ? editTextName.getText().toString().trim() : "";
        String email = editTextEmail.getText() != null ? editTextEmail.getText().toString().trim() : "";
        String subject = editTextSubject.getText() != null ? editTextSubject.getText().toString().trim() : "";
        String message = editTextMessage.getText() != null ? editTextMessage.getText().toString().trim() : "";

        // Validate inputs
        boolean isValid = true;

        if (TextUtils.isEmpty(name)) {
            inputLayoutName.setError(getString(R.string.contact_error_name_required));
            isValid = false;
        }

        if (TextUtils.isEmpty(email)) {
            inputLayoutEmail.setError(getString(R.string.contact_error_email_required));
            isValid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            inputLayoutEmail.setError(getString(R.string.contact_error_email_invalid));
            isValid = false;
        }

        if (TextUtils.isEmpty(subject)) {
            inputLayoutSubject.setError(getString(R.string.contact_error_subject_required));
            isValid = false;
        }

        if (TextUtils.isEmpty(message)) {
            inputLayoutMessage.setError(getString(R.string.contact_error_message_required));
            isValid = false;
        } else if (message.length() < 10) {
            inputLayoutMessage.setError(getString(R.string.contact_error_message_too_short));
            isValid = false;
        }

        if (isValid) {
            // Here you would typically send the data to a server
            // For now, we'll just show a success dialog
            showSuccessDialog();
            // Clear form
            clearForm();
        } else {
            // Scroll to first error
            scrollToFirstError();
        }
    }

    private void clearErrors() {
        inputLayoutName.setError(null);
        inputLayoutEmail.setError(null);
        inputLayoutSubject.setError(null);
        inputLayoutMessage.setError(null);
    }

    private void clearForm() {
        editTextName.setText("");
        editTextEmail.setText("");
        editTextSubject.setText("");
        editTextMessage.setText("");
        clearErrors();
    }

    private void scrollToFirstError() {
        if (inputLayoutName.getError() != null) {
            editTextName.requestFocus();
        } else if (inputLayoutEmail.getError() != null) {
            editTextEmail.requestFocus();
        } else if (inputLayoutSubject.getError() != null) {
            editTextSubject.requestFocus();
        } else if (inputLayoutMessage.getError() != null) {
            editTextMessage.requestFocus();
        }
    }

    private void showSuccessDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.contact_success_title)
                .setMessage(R.string.contact_success_message)
                .setPositiveButton(R.string.contact_ok, (dialog, which) -> dialog.dismiss())
                .setIcon(android.R.drawable.ic_dialog_info)
                .show();
    }
}
