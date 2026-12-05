package com.fundoonotes.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/users")
public class PasswordResetPageController {

    private static final String HTML_TEMPLATE =
            "<!DOCTYPE html>" +
            "<html lang=\"en\">" +
            "<head>" +
            "<meta charset=\"UTF-8\">" +
            "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
            "<title>Reset Password - Fundoo Notes</title>" +
            "<style>" +
            "body { font-family: Arial, sans-serif; background: #f5f5f5; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }" +
            ".card { background: white; padding: 2rem; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); width: 100%; max-width: 400px; }" +
            "h2 { color: #333; margin-top: 0; text-align: center; }" +
            ".form-group { margin-bottom: 1rem; }" +
            "label { display: block; margin-bottom: 0.5rem; color: #555; font-weight: 600; }" +
            "input[type=\"password\"] { width: 100%; padding: 0.75rem; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; font-size: 1rem; }" +
            "button { width: 100%; padding: 0.75rem; background: #2563eb; color: white; border: none; border-radius: 4px; font-size: 1rem; font-weight: 600; cursor: pointer; }" +
            "button:hover { background: #1d4ed8; }" +
            "button:disabled { background: #9ca3af; cursor: not-allowed; }" +
            "#message { margin-top: 1rem; text-align: center; font-size: 0.9rem; }" +
            ".success { color: #16a34a; }" +
            ".error { color: #dc2626; }" +
            "</style>" +
            "</head>" +
            "<body>" +
            "<div class=\"card\">" +
            "<h2>Reset Password</h2>" +
            "<form id=\"resetForm\" data-token=\"\">" +
            "<div class=\"form-group\">" +
            "<label for=\"newPassword\">New Password</label>" +
            "<input type=\"password\" id=\"newPassword\" name=\"newPassword\" required minlength=\"6\">" +
            "</div>" +
            "<div class=\"form-group\">" +
            "<label for=\"confirmPassword\">Confirm Password</label>" +
            "<input type=\"password\" id=\"confirmPassword\" name=\"confirmPassword\" required minlength=\"6\">" +
            "</div>" +
            "<button type=\"submit\" id=\"submitBtn\">Reset Password</button>" +
            "</form>" +
            "<div id=\"message\"></div>" +
            "</div>" +
            "<script>" +
            "const token = document.getElementById('resetForm').dataset.token;" +
            "const form = document.getElementById('resetForm');" +
            "const message = document.getElementById('message');" +
            "const submitBtn = document.getElementById('submitBtn');" +
            "form.addEventListener('submit', async (e) => {" +
            "e.preventDefault();" +
            "message.textContent = '';" +
            "message.className = '';" +
            "const newPassword = document.getElementById('newPassword').value;" +
            "const confirmPassword = document.getElementById('confirmPassword').value;" +
            "if (newPassword !== confirmPassword) {" +
            "message.className = 'error';" +
            "message.textContent = 'Passwords do not match.';" +
            "return;" +
            "}" +
            "submitBtn.disabled = true;" +
            "submitBtn.textContent = 'Resetting...';" +
            "try {" +
            "const response = await fetch('/api/users/reset-password', {" +
            "method: 'POST'," +
            "headers: { 'Content-Type': 'application/json' }," +
            "body: JSON.stringify({ token, newPassword })" +
            "});" +
            "if (response.ok) {" +
            "message.className = 'success';" +
            "message.textContent = 'Password reset successfully. You can now log in.';" +
            "form.reset();" +
            "} else {" +
            "const errorData = await response.json().catch(() => ({}));" +
            "message.className = 'error';" +
            "message.textContent = errorData.message || 'Password reset failed.';" +
            "}" +
            "} catch (err) {" +
            "message.className = 'error';" +
            "message.textContent = 'Network error. Please try again.';" +
            "} finally {" +
            "submitBtn.disabled = false;" +
            "submitBtn.textContent = 'Reset Password';" +
            "}" +
            "});" +
            "</script>" +
            "</body>" +
            "</html>";

    @GetMapping(
            value = "/reset-password-page",
            produces = MediaType.TEXT_HTML_VALUE
    )
    public ResponseEntity<String> resetPasswordPage(
            @RequestParam String token
    ) {

        String safeToken = URLEncoder.encode(token, StandardCharsets.UTF_8);
        String html = HTML_TEMPLATE.replace("data-token=\"\"", "data-token=\"" + safeToken + "\"");

        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(html);
    }
}
