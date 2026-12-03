/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2022-2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

@file:Suppress("UnstableApiUsage")

import extension.allFeaturesApi
import extension.setupDependencyInjection
import extension.testCommonDependencies

plugins {
    id("io.element.android-compose-library")
    id("kotlin-parcelize")
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "io.element.android.appnav"
}

setupDependencyInjection()

dependencies {
    allFeaturesApi(project)

    implementation(projects.libraries.core)
    implementation(projects.libraries.accountselect.api)
    implementation(projects.libraries.androidutils)
    implementation(projects.libraries.architecture)
    implementation(projects.libraries.network)
    implementation(projects.libraries.deeplink.api)
    implementation(projects.libraries.featureflag.api)
    implementation(projects.libraries.matrix.api)
    implementation(projects.libraries.oauth.api)
    implementation(projects.libraries.permissions.api)
    implementation(projects.libraries.preferences.api)
    implementation(projects.libraries.push.api)
    implementation(projects.libraries.pushproviders.api)
    implementation(projects.libraries.designsystem)
    implementation(projects.libraries.matrixui)
    implementation(projects.libraries.matrixmedia.api)
    implementation(projects.libraries.sessionStorage.api)
    implementation(projects.libraries.uiCommon)
    implementation(projects.libraries.uiStrings)
    implementation(projects.features.login.api)

    implementation(libs.coil)

    implementation(projects.features.announcement.api)
    implementation(projects.features.callnative.api)
    implementation(projects.features.ftue.api)
    implementation(projects.features.linknewdevice.api)
    implementation(projects.features.migration.api)
    implementation(projects.features.share.api)

    implementation(projects.services.apperror.api)
    implementation(projects.services.appnavstate.api)
    implementation(projects.services.analytics.api)
    implementation(platform(libs.network.retrofit.bom))
    implementation(libs.network.retrofit)
    implementation(libs.serialization.json)

    testCommonDependencies(libs)
    testImplementation(projects.libraries.accountselect.test)
    testImplementation(projects.libraries.featureflag.test)
    testImplementation(projects.libraries.matrix.test)
    testImplementation(projects.libraries.matrixmedia.test)
    testImplementation(projects.libraries.oauth.test)
    testImplementation(projects.libraries.permissions.test)
    testImplementation(projects.features.login.test)
    testImplementation(projects.features.share.test)
    testImplementation(projects.libraries.androidutils)
    testImplementation(projects.libraries.sessionStorage.test)
    testImplementation(platform(libs.network.okhttp.bom))
    testImplementation(libs.network.mockwebserver)
    testImplementation(libs.network.okhttp)
    testImplementation(platform(libs.network.retrofit.bom))
    testImplementation(libs.network.retrofit)
    testImplementation(libs.network.retrofit.converter.serialization)
    testImplementation(projects.libraries.preferences.test)
    testImplementation(projects.libraries.push.test)
    testImplementation(projects.libraries.pushproviders.test)
    testImplementation(projects.features.announcement.test)
    testImplementation(projects.features.forward.test)
    testImplementation(projects.features.messages.test)
    testImplementation(projects.features.migration.test)
    testImplementation(projects.features.networkmonitor.test)
    testImplementation(projects.features.preferences.test)
    testImplementation(projects.features.rageshake.test)
    testImplementation(projects.features.signedout.test)
    testImplementation(projects.services.apperror.test)
    testImplementation(projects.services.appnavstate.test)
    testImplementation(projects.services.analytics.test)
}
