package com.techpp.glass;

import android.app.Application;

/**
 * Runs whenever Talkies' process starts, whatever started it. The watch over the accessibility service begins here and
 * not in Home: after Fire TV's force stop the process comes back while the TV is going to sleep, and Home never gets
 * as far as onStart (issue #33).
 */
public class App extends Application {
    @Override public void onCreate() {
        super.onCreate();
        ServiceRepair.watch(this);
    }
}
