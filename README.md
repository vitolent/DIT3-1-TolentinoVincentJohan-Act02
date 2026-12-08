# MultiHello

## Reflection
**What did you observe about the app lifecycle when switching between screens or minimizing the app?**
Opening Screen 2 paused Screen 1, then created, started, and resumed Screen 2 before Screen 1 stopped. Pressing Back restarted Screen 1 and destroyed Screen 2. Minimizing called onPause and onStop, and reopening called onRestart, onStart, and onResume.

**What did you learn about activity management in Android?**
Android manages each activity's state through lifecycle methods. Intents handle navigation between activities, and each method is the right place to set up, pause, save, or release resources.