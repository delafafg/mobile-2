package ru.mirea.nefimov.securitymonitor.data.prefs;

import android.content.Context;
import android.content.SharedPreferences;

import ru.mirea.nefimov.securitymonitor.domain.model.UserRole;
import ru.mirea.nefimov.securitymonitor.domain.model.UserSession;

public class SessionStorage {
    private static final String PREF_NAME = "security_monitor_prefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_ROLE = "role";

    private final SharedPreferences sharedPreferences;

    public SessionStorage(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void save(UserSession session) {
        sharedPreferences.edit()
                .putString(KEY_USERNAME, session.getUsername())
                .putString(KEY_ROLE, session.getRole().name())
                .apply();
    }

    public UserSession get() {
        String username = sharedPreferences.getString(KEY_USERNAME, null);
        String roleRaw = sharedPreferences.getString(KEY_ROLE, null);
        if (username == null || roleRaw == null) {
            return UserSession.guest();
        }
        UserRole role;
        try {
            role = UserRole.valueOf(roleRaw);
        } catch (IllegalArgumentException ex) {
            role = UserRole.GUEST;
        }
        return new UserSession(username, role);
    }

    public void clear() {
        sharedPreferences.edit().clear().apply();
    }
}
