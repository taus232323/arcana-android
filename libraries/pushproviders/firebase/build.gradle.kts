/*
 * Copyright (c) 2025 Element Creations Ltd.
 * Copyright 2023-2025 New Vector Ltd.
 *
 * SPDX-License-Identifier: AGPL-3.0-only OR LicenseRef-Element-Commercial.
 * Please see LICENSE files in the repository root for full details.
 */

@file:Suppress("UnstableApiUsage")

import extension.readLocalProperty
import extension.setupDependencyInjection
import extension.testCommonDependencies

plugins {
    id("io.element.android-library")
}

android {
    namespace = "io.element.android.libraries.pushproviders.firebase"

    buildFeatures {
        resValues = true
    }

    defaultConfig {
        val firebaseApiKey = System.getenv("ARCANA_FIREBASE_API_KEY")
            ?: readLocalProperty("firebase.apiKey")
            ?: ""
        if (firebaseApiKey.isEmpty()) {
            logger.warn(
                "firebase.apiKey / ARCANA_FIREBASE_API_KEY is not set. " +
                    "FCM will not work until you add it to local.properties or CI secrets."
            )
        }
        resValue("string", "google_api_key", firebaseApiKey)
        resValue("string", "google_crash_reporting_api_key", firebaseApiKey)
    }

    buildTypes {
        getByName("release") {
            consumerProguardFiles("consumer-rules.keep")
        }
        register("nightly") {
            consumerProguardFiles("consumer-rules.keep")
            matchingFallbacks += listOf("release")
        }
    }
}

setupDependencyInjection()

dependencies {
    implementation(libs.androidx.corektx)
    implementation(projects.features.enterprise.api)
    implementation(projects.libraries.architecture)
    implementation(projects.libraries.core)
    implementation(projects.libraries.di)
    implementation(projects.libraries.matrix.api)
    implementation(projects.libraries.push.api)
    implementation(projects.libraries.sessionStorage.api)
    implementation(projects.libraries.troubleshoot.api)
    implementation(projects.services.toolbox.api)

    implementation(projects.libraries.pushstore.api)
    implementation(projects.libraries.pushproviders.api)

    api(platform(libs.google.firebase.bom))
    api("com.google.firebase:firebase-messaging") {
        exclude(group = "com.google.firebase", module = "firebase-core")
        exclude(group = "com.google.firebase", module = "firebase-analytics")
        exclude(group = "com.google.firebase", module = "firebase-measurement-connector")
    }

    testCommonDependencies(libs)
    testImplementation(projects.libraries.matrix.test)
    testImplementation(projects.libraries.push.test)
    testImplementation(projects.libraries.pushstore.test)
    testImplementation(projects.libraries.sessionStorage.test)
    testImplementation(projects.libraries.troubleshoot.test)
    testImplementation(projects.services.toolbox.test)
}
