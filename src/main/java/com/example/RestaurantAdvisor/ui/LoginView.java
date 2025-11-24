package com.example.RestaurantAdvisor.ui;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.login.LoginOverlay;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.WebAttributes;

@Route("login")
@PageTitle("Login | RestaurantAdvisor")
public class LoginView extends Composite<LoginOverlay> {

    @Autowired
    public LoginView(HttpServletRequest request) {
        LoginOverlay loginOverlay = getContent();

        // Set Spring Security login endpoint
        loginOverlay.setAction("login");
        loginOverlay.setOpened(true);
        loginOverlay.setForgotPasswordButtonVisible(false);

        // Customize labels/messages (optional)
        LoginI18n i18n = LoginI18n.createDefault();
        i18n.getForm().setUsername("Username");
        i18n.getForm().setPassword("Password");
        i18n.getForm().setSubmit("Sign in");
        i18n.getErrorMessage().setTitle("Login failed");
        i18n.getErrorMessage().setMessage("Check your username and password");
        loginOverlay.setI18n(i18n);

        // Show error if login failed
        HttpSession session = request.getSession(false);
        if (session != null) {
            Exception ex = (Exception) session.getAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);
            loginOverlay.setError(ex != null);
        }
    }
}