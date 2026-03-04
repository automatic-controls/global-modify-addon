
# Advanced Global Modify

---
> **WebCTRL** is a trademark of Automated Logic Corporation. Any other trademarks mentioned herein are the property of their respective owners.
---

## Overview

This add-on functions similarly to the built-in global modify tool, but includes additional features like regular expression support and editing multiple expressions at once. The [Rest API add-on](https://github.com/automatic-controls/rest-api-addon) is a required dependency for this utility to function.

## :rocket: Installation

1. If signed add-ons are required, copy the authenticating certificate [*ACES.cer*](https://github.com/automatic-controls/addon-dev-script/blob/main/ACES.cer?raw=true) to the `./programdata/addons` directory of your **WebCTRL** installation folder.
2. Ensure the [Rest API add-on](https://github.com/automatic-controls/rest-api-addon) is installed (v0.1.7 or later).
3. Install [*AdvGlobalModify.addon*](https://github.com/automatic-controls/global-modify-addon/releases/latest/download/AdvGlobalModify.addon) using the **WebCTRL** interface.
4. Logout and login to **WebCTRL** to refresh your session. You should see a new option in the system dropdown menu in the top-right corner: **Adv. Global Modify**.

## :hammer_and_wrench: Usage

Navigate to an equipment location on the geographic or network tree. Clicking the **Adv. Global Modify** option in the system menu will open a popup allowing users to modify one or more node expressions. Expression autocompletion is supported so that the user can see which nodes are available while typing. Or you can also copy expressions directly from the built-in global modify tool (**ALT+CLICK** on a property).

![](./images/main.png)