#! /bin/bash

# Copyright (c) 2025 Element Creations Ltd.
# Copyright 2023-2024 New Vector Ltd.
#
# SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
# Please see LICENSE files in the repository root for full details.

# Simulate a notification click.
# Format is:
# arcana://open/{sessionId} to open a session
# arcana://open/{sessionId}/{roomId} to open a room
# arcana://open/{sessionId}/{roomId}/{threadId} to open a thread
#
# Adapt the package name to the installed variant (e.g. ru.celesteai.arcana, ru.celesteai.arcana.debug, ru.celesteai.arcana.nightly).
PACKAGE="ru.celesteai.arcana.debug"
COMPONENT="${PACKAGE}/io.element.android.x.MainActivity"

# Open a session
# adb shell am start -n ${COMPONENT} -a android.intent.action.VIEW -d arcana://open/@benoit10518:matrix.org
# Open a room
adb shell am start -n ${COMPONENT} -a android.intent.action.VIEW -d arcana://open/@benoit10518:matrix.org/!dehdDVSkabQLZFYrgo:matrix.org
# Open a thread
# adb shell am start -n ${COMPONENT} -a android.intent.action.VIEW -d arcana://open/@benoit10518:matrix.org/!dehdDVSkabQLZFYrgo:matrix.org/\\\$threadId
