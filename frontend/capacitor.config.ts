import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'com.coosiks.mslift',
  appName: 'MSLift',
  webDir: 'dist',
  server: {
    androidScheme: 'https',
    iosScheme: 'mslift',
    cleartext: true
  },
  plugins: {
    LocalNotifications: {
      smallIcon: 'ic_launcher',
      iconColor: '#6366f1'
    }
  },
  ios: {
    contentInset: 'always'
  }
};

export default config;
