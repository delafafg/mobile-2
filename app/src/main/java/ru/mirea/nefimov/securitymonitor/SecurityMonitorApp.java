package ru.mirea.nefimov.securitymonitor;

import android.app.Application;

import ru.mirea.nefimov.securitymonitor.di.AppContainer;

public class SecurityMonitorApp extends Application {
    private AppContainer appContainer;

    @Override
    public void onCreate() {
        super.onCreate();
        appContainer = new AppContainer(this);
    }

    public AppContainer getAppContainer() {
        return appContainer;
    }
}
