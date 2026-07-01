import { defineConfig } from '@playwright/test';

export default defineConfig({
  testDir: '.',
  timeout: 30000,
  use: {
    // Capture trace, screenshots and video for all tests so reports include
    // full diagnostic artifacts (screenshots/videos/traces). Change to
    // 'retain-on-failure' or 'off' to reduce disk usage if desired.
    trace: 'on',
    screenshot: 'on',
    video: 'on',
  },
  reporter: [
    ['list'],
    ['junit', { outputFile: 'results.xml' }],
    ['html', { open: 'never', outputFolder: 'playwright-report' }],
    ['allure-playwright', { detail: true, outputFolder: 'allure-results' }]
  ],
});
