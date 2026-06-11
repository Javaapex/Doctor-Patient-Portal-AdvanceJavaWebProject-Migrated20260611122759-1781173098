import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://127.0.0.1:58702';

test('UI route /admin/doctor.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/doctor.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/edit_doctor.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/edit_doctor.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/index.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/patient.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/patient.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/view_doctor.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/view_doctor.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin_login.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin_login.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /change_password.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/change_password.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/comment.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/comment.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/edit_profile.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/edit_profile.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/index.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/patient.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/patient.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor_login.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor_login.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /index.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /signup.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/signup.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /user_appointment.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/user_appointment.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /user_login.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/user_login.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /view_appointment.jsp loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/view_appointment.jsp`);
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
