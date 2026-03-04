function getDBID() {
  try {
    const m = window.location.href.match(/\/~dbid\/(\d+)/);
    if (m) {
      return Number(m[1]);
    } else if (window.top?.document) {
      return Array.from(
        Array.from(window.top.document.querySelectorAll('IFRAME') ?? []).find(
          iframe => iframe.src.includes('/navpane/')
        )?.contentWindow?.document?.querySelectorAll('IFRAME') ?? []
      ).map(
        iframe => {
          if (iframe?.contentWindow?.getSelectedDbid && typeof iframe.contentWindow.getSelectedDbid === 'function') {
            try {
              return Number(iframe.contentWindow.getSelectedDbid());
            } catch (e) {
              return null;
            }
          } else {
            return null;
          }
        }
      ).find(item => item !== null) ?? null;
    }
  } catch (e) {
    console.error(e);
    return null;
  }
}
const dbid = getDBID();
const type = "exportPropertiesPopup";
const path = "/__NAME__/index.html";
const urlParams = {
  dialog: true
};
if (dbid){
  urlParams.dbid = dbid;
}
const features = {
  "modal": true,
  "width": "1000",
  "height": "800"
};
const parameters = null;
const callback = null;
top.Dialogs.open(type, path, urlParams, features, parameters, callback);