'use strict';

console.log('[ServiceWorker] Registering...');
self.addEventListener('push', function(event) {
  console.log('[ServiceWorker] Registering');
  const title = 'Comunicacion Angular Web Push Notification';
  const options = {
    body: event.data.text(),
  };

  event.waitUntil(self.registration.showNotification(title, options));
});

