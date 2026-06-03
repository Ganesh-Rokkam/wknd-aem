document.addEventListener('DOMContentLoaded', function () {
  const components = document.querySelectorAll('.games-list-component');

  if (!components.length) {
    return;
  }

  components.forEach(function (component) {
    const gameId = component.dataset.gameId;
    const resultContainer = component.querySelector('.games-servlet-result');
    const schedulerEl = component.querySelector('.games-servlet-scheduler-result');

    function loadGameDetails() {
      if (!gameId || !resultContainer) {
        return;
      }

      fetch('/bin/wknd/gameById?id=' + gameId)
        .then(response => response.json())
        .then(data => {
          resultContainer.innerHTML =
            '<h3>Servlet JSON Result</h3>' +
            '<p><strong>Name:</strong> ' + data.name + '</p>' +
            '<p><strong>Engine:</strong> ' + data.engine + '</p>' +
            '<p><strong>ID:</strong> ' + data.id + '</p>';
        })
        .catch(() => {
          resultContainer.innerHTML = '<p>Servlet call failed</p>';
        });
    }

    function loadSchedulerStatus() {
      if (!schedulerEl) {
        return;
      }

      fetch('/bin/wknd/scheduler-status')
        .then(response => response.text())
        .then(data => {
          schedulerEl.innerHTML =
            '<h3>Scheduler Result</h3>' +
            '<p><strong>Result:</strong> ' + data + '</p>';
        })
        .catch(() => {
          schedulerEl.innerHTML = '<p>Servlet Scheduler call failed</p>';
        });
    }

    loadGameDetails();
    loadSchedulerStatus();

    setInterval(function () {
      loadSchedulerStatus();
      console.log('scheduler updated in 30 sec');
    }, 30000);
  });
});