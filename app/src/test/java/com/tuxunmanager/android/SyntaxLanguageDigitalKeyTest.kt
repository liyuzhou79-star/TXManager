package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageDigitalKeyTest: digital key audit tests
 * in v0.1.414 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageDigitalKeyTest {

    @Test
    fun digitalkey414KotlinJavaScala() {
        // v0.1.414 digital key audit: Kotlin DigitalKey and CarKey, Java unlockVehicle, Scala DigitalKey, IdentityCredentialStore dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "IdentityCredentialStore", "val", "IdentityCredential", "val", "PresentationSession", "val", "DigitalCredential", "val", "GetDigitalCredentialOption", "val", "WalletObjectsClient", "val", "GenericObject", "val", "PassObject", "val", "remoteLock", "val", "DigitalKey", "val", "CarKey", "val", "DigitalCarKey", "val", "VehicleKey", "val", "HomeKey", "val", "HotelKey", "val", "AccessKey", "val", "AccessCard", "val", "DoorKey", "val", "KeyFob", "val", "ScooterKey", "val", "CorporateBadge", "val", "CampusId", "val", "DigitalKeyProfile", "val", "EntitlementProfile", "val", "OwnerDevice", "val", "FriendDevice", "val", "CarAnchor", "val", "DigitalKeyApplet", "val", "AccessCredential", "val", "AccessDocument", "val", "RevocationDocument", "val", "CredentialIssuer", "val", "AccessManager", "val", "SecureElementPass", "val", "SharingInvitation", "val", "KeyTrackingServer", "val", "PresentmentModel", "val", "PresentmentSource", "val", "SimplePresentmentSource", "val", "PresentmentMechanism", "val", "CredentialPresentmentData", "val", "CredentialPresentmentSelection", "val", "DocumentStore", "val", "DocumentTypeRepository", "val", "MdocCredential", "val", "SdJwtVcCredential", "val", "CredentialManagerPresentmentActivity", "val", "PresentmentCanceled", "val", "PresentmentTimeout", "val", "Aliro", "val", "SetAliroReaderConfig", "val", "ClearAliroReaderConfig", "val", "lockVehicle", "val", "unlockVehicle", "val", "startVehicle", "val", "shareCarKey", "val", "revokeKey", "val", "suspendDigitalKey", "val", "terminateDigitalKey", "val", "provisionDigitalKey", "val", "pairVehicle", "val", "ownerPairing", "val", "passiveEntry", "val", "passiveStart", "val", "keySharing", "val", "createDigitalKey", "val", "addCarKey", "val", "getDigitalKey", "val", "deleteDigitalKey", "val", "isDigitalKeySupported", "val", "hasDigitalKey", "val", "unlockDoor", "val", "lockDoor", "val", "openTrunk", "val", "remoteUnlock", "val", "revokeDigitalKey", "val", "presentCredential", "val", "startPresentment", "val", "digitalCredentialsPresentment", "val", "DIGITAL_KEY", "val", "CAR_KEY", "val", "HOME_KEY", "val", "HOTEL_KEY", "val", "ACCESS_KEY", "val", "val", "unlock", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: IdentityCredentialStore = x; val a1: IdentityCredential = x; val a2: PresentationSession = x; val a3: DigitalCredential = x; val a4: GetDigitalCredentialOption = x; val a5: WalletObjectsClient = x; val a6: GenericObject = x; val a7: PassObject = x; val a8: remoteLock = x; val a9: DigitalKey = x; val a10: CarKey = x; val a11: DigitalCarKey = x; val a12: VehicleKey = x; val a13: HomeKey = x; val a14: HotelKey = x; val a15: AccessKey = x; val a16: AccessCard = x; val a17: DoorKey = x; val a18: KeyFob = x; val a19: ScooterKey = x; val a20: CorporateBadge = x; val a21: CampusId = x; val a22: DigitalKeyProfile = x; val a23: EntitlementProfile = x; val a24: OwnerDevice = x; val a25: FriendDevice = x; val a26: CarAnchor = x; val a27: DigitalKeyApplet = x; val a28: AccessCredential = x; val a29: AccessDocument = x; val a30: RevocationDocument = x; val a31: CredentialIssuer = x; val a32: AccessManager = x; val a33: SecureElementPass = x; val a34: SharingInvitation = x; val a35: KeyTrackingServer = x; val a36: PresentmentModel = x; val a37: PresentmentSource = x; val a38: SimplePresentmentSource = x; val a39: PresentmentMechanism = x; val a40: CredentialPresentmentData = x; val a41: CredentialPresentmentSelection = x; val a42: DocumentStore = x; val a43: DocumentTypeRepository = x; val a44: MdocCredential = x; val a45: SdJwtVcCredential = x; val a46: CredentialManagerPresentmentActivity = x; val a47: PresentmentCanceled = x; val a48: PresentmentTimeout = x; val a49: Aliro = x; val a50: SetAliroReaderConfig = x; val a51: ClearAliroReaderConfig = x; val a52: lockVehicle = x; val a53: unlockVehicle = x; val a54: startVehicle = x; val a55: shareCarKey = x; val a56: revokeKey = x; val a57: suspendDigitalKey = x; val a58: terminateDigitalKey = x; val a59: provisionDigitalKey = x; val a60: pairVehicle = x; val a61: ownerPairing = x; val a62: passiveEntry = x; val a63: passiveStart = x; val a64: keySharing = x; val a65: createDigitalKey = x; val a66: addCarKey = x; val a67: getDigitalKey = x; val a68: deleteDigitalKey = x; val a69: isDigitalKeySupported = x; val a70: hasDigitalKey = x; val a71: unlockDoor = x; val a72: lockDoor = x; val a73: openTrunk = x; val a74: remoteUnlock = x; val a75: revokeDigitalKey = x; val a76: presentCredential = x; val a77: startPresentment = x; val a78: digitalCredentialsPresentment = x; val a79: DIGITAL_KEY = x; val a80: CAR_KEY = x; val a81: HOME_KEY = x; val a82: HOTEL_KEY = x; val a83: ACCESS_KEY = x; val a84: key = x; val a85: unlock = x; val a86: access = x; val a87: presentment = x; val a88: credential = x; val a89: vehicle = x; val a90: owner = x; val a91: badge = x; val a92: reader = x; val a93: lock = x; val a94: android = x; val a95: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IdentityCredentialStore = x; val a1: IdentityCredential = x; val a2: PresentationSession = x; val a3: DigitalCredential = x; val a4: GetDigitalCredentialOption = x; val a5: WalletObjectsClient = x; val a6: GenericObject = x; val a7: PassObject = x; val a8: remoteLock = x; val a9: DigitalKey = x; val a10: CarKey = x; val a11: DigitalCarKey = x; val a12: VehicleKey = x; val a13: HomeKey = x; val a14: HotelKey = x; val a15: AccessKey = x; val a16: AccessCard = x; val a17: DoorKey = x; val a18: KeyFob = x; val a19: ScooterKey = x; val a20: CorporateBadge = x; val a21: CampusId = x; val a22: DigitalKeyProfile = x; val a23: EntitlementProfile = x; val a24: OwnerDevice = x; val a25: FriendDevice = x; val a26: CarAnchor = x; val a27: DigitalKeyApplet = x; val a28: AccessCredential = x; val a29: AccessDocument = x; val a30: RevocationDocument = x; val a31: CredentialIssuer = x; val a32: AccessManager = x; val a33: SecureElementPass = x; val a34: SharingInvitation = x; val a35: KeyTrackingServer = x; val a36: PresentmentModel = x; val a37: PresentmentSource = x; val a38: SimplePresentmentSource = x; val a39: PresentmentMechanism = x; val a40: CredentialPresentmentData = x; val a41: CredentialPresentmentSelection = x; val a42: DocumentStore = x; val a43: DocumentTypeRepository = x; val a44: MdocCredential = x; val a45: SdJwtVcCredential = x; val a46: CredentialManagerPresentmentActivity = x; val a47: PresentmentCanceled = x; val a48: PresentmentTimeout = x; val a49: Aliro = x; val a50: SetAliroReaderConfig = x; val a51: ClearAliroReaderConfig = x; val a52: lockVehicle = x; val a53: unlockVehicle = x; val a54: startVehicle = x; val a55: shareCarKey = x; val a56: revokeKey = x; val a57: suspendDigitalKey = x; val a58: terminateDigitalKey = x; val a59: provisionDigitalKey = x; val a60: pairVehicle = x; val a61: ownerPairing = x; val a62: passiveEntry = x; val a63: passiveStart = x; val a64: keySharing = x; val a65: createDigitalKey = x; val a66: addCarKey = x; val a67: getDigitalKey = x; val a68: deleteDigitalKey = x; val a69: isDigitalKeySupported = x; val a70: hasDigitalKey = x; val a71: unlockDoor = x; val a72: lockDoor = x; val a73: openTrunk = x; val a74: remoteUnlock = x; val a75: revokeDigitalKey = x; val a76: presentCredential = x; val a77: startPresentment = x; val a78: digitalCredentialsPresentment = x; val a79: DIGITAL_KEY = x; val a80: CAR_KEY = x; val a81: HOME_KEY = x; val a82: HOTEL_KEY = x; val a83: ACCESS_KEY = x; val a84: key = x; val a85: unlock = x; val a86: access = x; val a87: presentment = x; val a88: credential = x; val a89: vehicle = x; val a90: owner = x; val a91: badge = x; val a92: reader = x; val a93: lock = x; val a94: android = x; val a95: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "unlock", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: FEATURE_DIGITAL_KEY = x; val a1: FEATURE_CAR_KEY = x; val a2: FEATURE_HOME_KEY = x; val a3: DigitalKeys = x; val a4: CarKeys = x; val a5: VehicleKeys = x; val a6: DigitalKeyManager = x; val a7: CarKeyManager = x; val a8: DigitalKeyService = x; val a9: DoorAccessManager = x; val a10: AccessControlManager = x; val a11: PresentmentSession = x; val a12: DigitalKeyException = x; val a13: CarKeyException = x; val a14: keyFob = x; val a15: digitalKey = x; val a16: carKey = x; val a17: homeKey = x; val a18: accessCard = x; val a19: doorKey = x; val a20: unlockCar = x; val a21: lockCar = x; val a22: startCar = x; val a23: shareDigitalKey = x; val a24: provisionKey = x; val a25: remoteStart = x; val a26: passiveUnlock = x; val a27: expressMode = x; val a28: ExpressMode = x; val a29: tapToUnlock = x; val a30: key = x; val a31: unlock = x; val a32: access = x; val a33: presentment = x; val a34: credential = x; val a35: vehicle = x; val a36: owner = x; val a37: badge = x; val a38: reader = x; val a39: android = x; val a40: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FEATURE_DIGITAL_KEY = x; val a1: FEATURE_CAR_KEY = x; val a2: FEATURE_HOME_KEY = x; val a3: DigitalKeys = x; val a4: CarKeys = x; val a5: VehicleKeys = x; val a6: DigitalKeyManager = x; val a7: CarKeyManager = x; val a8: DigitalKeyService = x; val a9: DoorAccessManager = x; val a10: AccessControlManager = x; val a11: PresentmentSession = x; val a12: DigitalKeyException = x; val a13: CarKeyException = x; val a14: keyFob = x; val a15: digitalKey = x; val a16: carKey = x; val a17: homeKey = x; val a18: accessCard = x; val a19: doorKey = x; val a20: unlockCar = x; val a21: lockCar = x; val a22: startCar = x; val a23: shareDigitalKey = x; val a24: provisionKey = x; val a25: remoteStart = x; val a26: passiveUnlock = x; val a27: expressMode = x; val a28: ExpressMode = x; val a29: tapToUnlock = x; val a30: key = x; val a31: unlock = x; val a32: access = x; val a33: presentment = x; val a34: credential = x; val a35: vehicle = x; val a36: owner = x; val a37: badge = x; val a38: reader = x; val a39: android = x; val a40: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("IdentityCredentialStore", "null", "IdentityCredential", "null", "PresentationSession", "null", "DigitalCredential", "null", "GetDigitalCredentialOption", "null", "WalletObjectsClient", "null", "GenericObject", "null", "PassObject", "null", "remoteLock", "null", "DigitalKey", "null", "CarKey", "null", "DigitalCarKey", "null", "VehicleKey", "null", "HomeKey", "null", "HotelKey", "null", "AccessKey", "null", "AccessCard", "null", "DoorKey", "null", "KeyFob", "null", "ScooterKey", "null", "CorporateBadge", "null", "CampusId", "null", "DigitalKeyProfile", "null", "EntitlementProfile", "null", "OwnerDevice", "null", "FriendDevice", "null", "CarAnchor", "null", "DigitalKeyApplet", "null", "AccessCredential", "null", "AccessDocument", "null", "RevocationDocument", "null", "CredentialIssuer", "null", "AccessManager", "null", "SecureElementPass", "null", "SharingInvitation", "null", "KeyTrackingServer", "null", "PresentmentModel", "null", "PresentmentSource", "null", "SimplePresentmentSource", "null", "PresentmentMechanism", "null", "CredentialPresentmentData", "null", "CredentialPresentmentSelection", "null", "DocumentStore", "null", "DocumentTypeRepository", "null", "MdocCredential", "null", "SdJwtVcCredential", "null", "CredentialManagerPresentmentActivity", "null", "PresentmentCanceled", "null", "PresentmentTimeout", "null", "Aliro", "null", "SetAliroReaderConfig", "null", "ClearAliroReaderConfig", "null", "lockVehicle", "null", "unlockVehicle", "null", "startVehicle", "null", "shareCarKey", "null", "revokeKey", "null", "suspendDigitalKey", "null", "terminateDigitalKey", "null", "provisionDigitalKey", "null", "pairVehicle", "null", "ownerPairing", "null", "passiveEntry", "null", "passiveStart", "null", "keySharing", "null", "createDigitalKey", "null", "addCarKey", "null", "getDigitalKey", "null", "deleteDigitalKey", "null", "isDigitalKeySupported", "null", "hasDigitalKey", "null", "unlockDoor", "null", "lockDoor", "null", "openTrunk", "null", "remoteUnlock", "null", "revokeDigitalKey", "null", "presentCredential", "null", "startPresentment", "null", "digitalCredentialsPresentment", "null", "DIGITAL_KEY", "null", "CAR_KEY", "null", "HOME_KEY", "null", "HOTEL_KEY", "null", "ACCESS_KEY", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; PresentationSession a2 = null; DigitalCredential a3 = null; GetDigitalCredentialOption a4 = null; WalletObjectsClient a5 = null; GenericObject a6 = null; PassObject a7 = null; remoteLock a8 = null; DigitalKey a9 = null; CarKey a10 = null; DigitalCarKey a11 = null; VehicleKey a12 = null; HomeKey a13 = null; HotelKey a14 = null; AccessKey a15 = null; AccessCard a16 = null; DoorKey a17 = null; KeyFob a18 = null; ScooterKey a19 = null; CorporateBadge a20 = null; CampusId a21 = null; DigitalKeyProfile a22 = null; EntitlementProfile a23 = null; OwnerDevice a24 = null; FriendDevice a25 = null; CarAnchor a26 = null; DigitalKeyApplet a27 = null; AccessCredential a28 = null; AccessDocument a29 = null; RevocationDocument a30 = null; CredentialIssuer a31 = null; AccessManager a32 = null; SecureElementPass a33 = null; SharingInvitation a34 = null; KeyTrackingServer a35 = null; PresentmentModel a36 = null; PresentmentSource a37 = null; SimplePresentmentSource a38 = null; PresentmentMechanism a39 = null; CredentialPresentmentData a40 = null; CredentialPresentmentSelection a41 = null; DocumentStore a42 = null; DocumentTypeRepository a43 = null; MdocCredential a44 = null; SdJwtVcCredential a45 = null; CredentialManagerPresentmentActivity a46 = null; PresentmentCanceled a47 = null; PresentmentTimeout a48 = null; Aliro a49 = null; SetAliroReaderConfig a50 = null; ClearAliroReaderConfig a51 = null; lockVehicle a52 = null; unlockVehicle a53 = null; startVehicle a54 = null; shareCarKey a55 = null; revokeKey a56 = null; suspendDigitalKey a57 = null; terminateDigitalKey a58 = null; provisionDigitalKey a59 = null; pairVehicle a60 = null; ownerPairing a61 = null; passiveEntry a62 = null; passiveStart a63 = null; keySharing a64 = null; createDigitalKey a65 = null; addCarKey a66 = null; getDigitalKey a67 = null; deleteDigitalKey a68 = null; isDigitalKeySupported a69 = null; hasDigitalKey a70 = null; unlockDoor a71 = null; lockDoor a72 = null; openTrunk a73 = null; remoteUnlock a74 = null; revokeDigitalKey a75 = null; presentCredential a76 = null; startPresentment a77 = null; digitalCredentialsPresentment a78 = null; DIGITAL_KEY a79 = null; CAR_KEY a80 = null; HOME_KEY a81 = null; HOTEL_KEY a82 = null; ACCESS_KEY a83 = null; key a84 = null; unlock a85 = null; access a86 = null; presentment a87 = null; credential a88 = null; vehicle a89 = null; owner a90 = null; badge a91 = null; reader a92 = null; lock a93 = null; android a94 = null; androidx a95 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; PresentationSession a2 = null; DigitalCredential a3 = null; GetDigitalCredentialOption a4 = null; WalletObjectsClient a5 = null; GenericObject a6 = null; PassObject a7 = null; remoteLock a8 = null; DigitalKey a9 = null; CarKey a10 = null; DigitalCarKey a11 = null; VehicleKey a12 = null; HomeKey a13 = null; HotelKey a14 = null; AccessKey a15 = null; AccessCard a16 = null; DoorKey a17 = null; KeyFob a18 = null; ScooterKey a19 = null; CorporateBadge a20 = null; CampusId a21 = null; DigitalKeyProfile a22 = null; EntitlementProfile a23 = null; OwnerDevice a24 = null; FriendDevice a25 = null; CarAnchor a26 = null; DigitalKeyApplet a27 = null; AccessCredential a28 = null; AccessDocument a29 = null; RevocationDocument a30 = null; CredentialIssuer a31 = null; AccessManager a32 = null; SecureElementPass a33 = null; SharingInvitation a34 = null; KeyTrackingServer a35 = null; PresentmentModel a36 = null; PresentmentSource a37 = null; SimplePresentmentSource a38 = null; PresentmentMechanism a39 = null; CredentialPresentmentData a40 = null; CredentialPresentmentSelection a41 = null; DocumentStore a42 = null; DocumentTypeRepository a43 = null; MdocCredential a44 = null; SdJwtVcCredential a45 = null; CredentialManagerPresentmentActivity a46 = null; PresentmentCanceled a47 = null; PresentmentTimeout a48 = null; Aliro a49 = null; SetAliroReaderConfig a50 = null; ClearAliroReaderConfig a51 = null; lockVehicle a52 = null; unlockVehicle a53 = null; startVehicle a54 = null; shareCarKey a55 = null; revokeKey a56 = null; suspendDigitalKey a57 = null; terminateDigitalKey a58 = null; provisionDigitalKey a59 = null; pairVehicle a60 = null; ownerPairing a61 = null; passiveEntry a62 = null; passiveStart a63 = null; keySharing a64 = null; createDigitalKey a65 = null; addCarKey a66 = null; getDigitalKey a67 = null; deleteDigitalKey a68 = null; isDigitalKeySupported a69 = null; hasDigitalKey a70 = null; unlockDoor a71 = null; lockDoor a72 = null; openTrunk a73 = null; remoteUnlock a74 = null; revokeDigitalKey a75 = null; presentCredential a76 = null; startPresentment a77 = null; digitalCredentialsPresentment a78 = null; DIGITAL_KEY a79 = null; CAR_KEY a80 = null; HOME_KEY a81 = null; HOTEL_KEY a82 = null; ACCESS_KEY a83 = null; key a84 = null; unlock a85 = null; access a86 = null; presentment a87 = null; credential a88 = null; vehicle a89 = null; owner a90 = null; badge a91 = null; reader a92 = null; lock a93 = null; android a94 = null; androidx a95 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FEATURE_DIGITAL_KEY a0 = null; FEATURE_CAR_KEY a1 = null; FEATURE_HOME_KEY a2 = null; DigitalKeys a3 = null; CarKeys a4 = null; VehicleKeys a5 = null; DigitalKeyManager a6 = null; CarKeyManager a7 = null; DigitalKeyService a8 = null; DoorAccessManager a9 = null; AccessControlManager a10 = null; PresentmentSession a11 = null; DigitalKeyException a12 = null; CarKeyException a13 = null; keyFob a14 = null; digitalKey a15 = null; carKey a16 = null; homeKey a17 = null; accessCard a18 = null; doorKey a19 = null; unlockCar a20 = null; lockCar a21 = null; startCar a22 = null; shareDigitalKey a23 = null; provisionKey a24 = null; remoteStart a25 = null; passiveUnlock a26 = null; expressMode a27 = null; ExpressMode a28 = null; tapToUnlock a29 = null; key a30 = null; unlock a31 = null; access a32 = null; presentment a33 = null; credential a34 = null; vehicle a35 = null; owner a36 = null; badge a37 = null; reader a38 = null; android a39 = null; androidx a40 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FEATURE_DIGITAL_KEY a0 = null; FEATURE_CAR_KEY a1 = null; FEATURE_HOME_KEY a2 = null; DigitalKeys a3 = null; CarKeys a4 = null; VehicleKeys a5 = null; DigitalKeyManager a6 = null; CarKeyManager a7 = null; DigitalKeyService a8 = null; DoorAccessManager a9 = null; AccessControlManager a10 = null; PresentmentSession a11 = null; DigitalKeyException a12 = null; CarKeyException a13 = null; keyFob a14 = null; digitalKey a15 = null; carKey a16 = null; homeKey a17 = null; accessCard a18 = null; doorKey a19 = null; unlockCar a20 = null; lockCar a21 = null; startCar a22 = null; shareDigitalKey a23 = null; provisionKey a24 = null; remoteStart a25 = null; passiveUnlock a26 = null; expressMode a27 = null; ExpressMode a28 = null; tapToUnlock a29 = null; key a30 = null; unlock a31 = null; access a32 = null; presentment a33 = null; credential a34 = null; vehicle a35 = null; owner a36 = null; badge a37 = null; reader a38 = null; android a39 = null; androidx a40 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "IdentityCredentialStore", "null", "val", "IdentityCredential", "null", "val", "PresentationSession", "null", "val", "DigitalCredential", "null", "val", "GetDigitalCredentialOption", "null", "val", "WalletObjectsClient", "null", "val", "GenericObject", "null", "val", "PassObject", "null", "val", "remoteLock", "null", "val", "DigitalKey", "null", "val", "CarKey", "null", "val", "DigitalCarKey", "null", "val", "VehicleKey", "null", "val", "HomeKey", "null", "val", "HotelKey", "null", "val", "AccessKey", "null", "val", "AccessCard", "null", "val", "DoorKey", "null", "val", "KeyFob", "null", "val", "ScooterKey", "null", "val", "CorporateBadge", "null", "val", "CampusId", "null", "val", "DigitalKeyProfile", "null", "val", "EntitlementProfile", "null", "val", "OwnerDevice", "null", "val", "FriendDevice", "null", "val", "CarAnchor", "null", "val", "DigitalKeyApplet", "null", "val", "AccessCredential", "null", "val", "AccessDocument", "null", "val", "RevocationDocument", "null", "val", "CredentialIssuer", "null", "val", "AccessManager", "null", "val", "SecureElementPass", "null", "val", "SharingInvitation", "null", "val", "KeyTrackingServer", "null", "val", "PresentmentModel", "null", "val", "PresentmentSource", "null", "val", "SimplePresentmentSource", "null", "val", "PresentmentMechanism", "null", "val", "CredentialPresentmentData", "null", "val", "CredentialPresentmentSelection", "null", "val", "DocumentStore", "null", "val", "DocumentTypeRepository", "null", "val", "MdocCredential", "null", "val", "SdJwtVcCredential", "null", "val", "CredentialManagerPresentmentActivity", "null", "val", "PresentmentCanceled", "null", "val", "PresentmentTimeout", "null", "val", "Aliro", "null", "val", "SetAliroReaderConfig", "null", "val", "ClearAliroReaderConfig", "null", "val", "lockVehicle", "null", "val", "unlockVehicle", "null", "val", "startVehicle", "null", "val", "shareCarKey", "null", "val", "revokeKey", "null", "val", "suspendDigitalKey", "null", "val", "terminateDigitalKey", "null", "val", "provisionDigitalKey", "null", "val", "pairVehicle", "null", "val", "ownerPairing", "null", "val", "passiveEntry", "null", "val", "passiveStart", "null", "val", "keySharing", "null", "val", "createDigitalKey", "null", "val", "addCarKey", "null", "val", "getDigitalKey", "null", "val", "deleteDigitalKey", "null", "val", "isDigitalKeySupported", "null", "val", "hasDigitalKey", "null", "val", "unlockDoor", "null", "val", "lockDoor", "null", "val", "openTrunk", "null", "val", "remoteUnlock", "null", "val", "revokeDigitalKey", "null", "val", "presentCredential", "null", "val", "startPresentment", "null", "val", "digitalCredentialsPresentment", "null", "val", "DIGITAL_KEY", "null", "val", "CAR_KEY", "null", "val", "HOME_KEY", "null", "val", "HOTEL_KEY", "null", "val", "ACCESS_KEY", "null", "val", "null", "val", "unlock", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: IdentityCredentialStore = null; val a1: IdentityCredential = null; val a2: PresentationSession = null; val a3: DigitalCredential = null; val a4: GetDigitalCredentialOption = null; val a5: WalletObjectsClient = null; val a6: GenericObject = null; val a7: PassObject = null; val a8: remoteLock = null; val a9: DigitalKey = null; val a10: CarKey = null; val a11: DigitalCarKey = null; val a12: VehicleKey = null; val a13: HomeKey = null; val a14: HotelKey = null; val a15: AccessKey = null; val a16: AccessCard = null; val a17: DoorKey = null; val a18: KeyFob = null; val a19: ScooterKey = null; val a20: CorporateBadge = null; val a21: CampusId = null; val a22: DigitalKeyProfile = null; val a23: EntitlementProfile = null; val a24: OwnerDevice = null; val a25: FriendDevice = null; val a26: CarAnchor = null; val a27: DigitalKeyApplet = null; val a28: AccessCredential = null; val a29: AccessDocument = null; val a30: RevocationDocument = null; val a31: CredentialIssuer = null; val a32: AccessManager = null; val a33: SecureElementPass = null; val a34: SharingInvitation = null; val a35: KeyTrackingServer = null; val a36: PresentmentModel = null; val a37: PresentmentSource = null; val a38: SimplePresentmentSource = null; val a39: PresentmentMechanism = null; val a40: CredentialPresentmentData = null; val a41: CredentialPresentmentSelection = null; val a42: DocumentStore = null; val a43: DocumentTypeRepository = null; val a44: MdocCredential = null; val a45: SdJwtVcCredential = null; val a46: CredentialManagerPresentmentActivity = null; val a47: PresentmentCanceled = null; val a48: PresentmentTimeout = null; val a49: Aliro = null; val a50: SetAliroReaderConfig = null; val a51: ClearAliroReaderConfig = null; val a52: lockVehicle = null; val a53: unlockVehicle = null; val a54: startVehicle = null; val a55: shareCarKey = null; val a56: revokeKey = null; val a57: suspendDigitalKey = null; val a58: terminateDigitalKey = null; val a59: provisionDigitalKey = null; val a60: pairVehicle = null; val a61: ownerPairing = null; val a62: passiveEntry = null; val a63: passiveStart = null; val a64: keySharing = null; val a65: createDigitalKey = null; val a66: addCarKey = null; val a67: getDigitalKey = null; val a68: deleteDigitalKey = null; val a69: isDigitalKeySupported = null; val a70: hasDigitalKey = null; val a71: unlockDoor = null; val a72: lockDoor = null; val a73: openTrunk = null; val a74: remoteUnlock = null; val a75: revokeDigitalKey = null; val a76: presentCredential = null; val a77: startPresentment = null; val a78: digitalCredentialsPresentment = null; val a79: DIGITAL_KEY = null; val a80: CAR_KEY = null; val a81: HOME_KEY = null; val a82: HOTEL_KEY = null; val a83: ACCESS_KEY = null; val a84: key = null; val a85: unlock = null; val a86: access = null; val a87: presentment = null; val a88: credential = null; val a89: vehicle = null; val a90: owner = null; val a91: badge = null; val a92: reader = null; val a93: lock = null; val a94: android = null; val a95: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IdentityCredentialStore = null; val a1: IdentityCredential = null; val a2: PresentationSession = null; val a3: DigitalCredential = null; val a4: GetDigitalCredentialOption = null; val a5: WalletObjectsClient = null; val a6: GenericObject = null; val a7: PassObject = null; val a8: remoteLock = null; val a9: DigitalKey = null; val a10: CarKey = null; val a11: DigitalCarKey = null; val a12: VehicleKey = null; val a13: HomeKey = null; val a14: HotelKey = null; val a15: AccessKey = null; val a16: AccessCard = null; val a17: DoorKey = null; val a18: KeyFob = null; val a19: ScooterKey = null; val a20: CorporateBadge = null; val a21: CampusId = null; val a22: DigitalKeyProfile = null; val a23: EntitlementProfile = null; val a24: OwnerDevice = null; val a25: FriendDevice = null; val a26: CarAnchor = null; val a27: DigitalKeyApplet = null; val a28: AccessCredential = null; val a29: AccessDocument = null; val a30: RevocationDocument = null; val a31: CredentialIssuer = null; val a32: AccessManager = null; val a33: SecureElementPass = null; val a34: SharingInvitation = null; val a35: KeyTrackingServer = null; val a36: PresentmentModel = null; val a37: PresentmentSource = null; val a38: SimplePresentmentSource = null; val a39: PresentmentMechanism = null; val a40: CredentialPresentmentData = null; val a41: CredentialPresentmentSelection = null; val a42: DocumentStore = null; val a43: DocumentTypeRepository = null; val a44: MdocCredential = null; val a45: SdJwtVcCredential = null; val a46: CredentialManagerPresentmentActivity = null; val a47: PresentmentCanceled = null; val a48: PresentmentTimeout = null; val a49: Aliro = null; val a50: SetAliroReaderConfig = null; val a51: ClearAliroReaderConfig = null; val a52: lockVehicle = null; val a53: unlockVehicle = null; val a54: startVehicle = null; val a55: shareCarKey = null; val a56: revokeKey = null; val a57: suspendDigitalKey = null; val a58: terminateDigitalKey = null; val a59: provisionDigitalKey = null; val a60: pairVehicle = null; val a61: ownerPairing = null; val a62: passiveEntry = null; val a63: passiveStart = null; val a64: keySharing = null; val a65: createDigitalKey = null; val a66: addCarKey = null; val a67: getDigitalKey = null; val a68: deleteDigitalKey = null; val a69: isDigitalKeySupported = null; val a70: hasDigitalKey = null; val a71: unlockDoor = null; val a72: lockDoor = null; val a73: openTrunk = null; val a74: remoteUnlock = null; val a75: revokeDigitalKey = null; val a76: presentCredential = null; val a77: startPresentment = null; val a78: digitalCredentialsPresentment = null; val a79: DIGITAL_KEY = null; val a80: CAR_KEY = null; val a81: HOME_KEY = null; val a82: HOTEL_KEY = null; val a83: ACCESS_KEY = null; val a84: key = null; val a85: unlock = null; val a86: access = null; val a87: presentment = null; val a88: credential = null; val a89: vehicle = null; val a90: owner = null; val a91: badge = null; val a92: reader = null; val a93: lock = null; val a94: android = null; val a95: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "unlock", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FEATURE_DIGITAL_KEY = null; val a1: FEATURE_CAR_KEY = null; val a2: FEATURE_HOME_KEY = null; val a3: DigitalKeys = null; val a4: CarKeys = null; val a5: VehicleKeys = null; val a6: DigitalKeyManager = null; val a7: CarKeyManager = null; val a8: DigitalKeyService = null; val a9: DoorAccessManager = null; val a10: AccessControlManager = null; val a11: PresentmentSession = null; val a12: DigitalKeyException = null; val a13: CarKeyException = null; val a14: keyFob = null; val a15: digitalKey = null; val a16: carKey = null; val a17: homeKey = null; val a18: accessCard = null; val a19: doorKey = null; val a20: unlockCar = null; val a21: lockCar = null; val a22: startCar = null; val a23: shareDigitalKey = null; val a24: provisionKey = null; val a25: remoteStart = null; val a26: passiveUnlock = null; val a27: expressMode = null; val a28: ExpressMode = null; val a29: tapToUnlock = null; val a30: key = null; val a31: unlock = null; val a32: access = null; val a33: presentment = null; val a34: credential = null; val a35: vehicle = null; val a36: owner = null; val a37: badge = null; val a38: reader = null; val a39: android = null; val a40: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FEATURE_DIGITAL_KEY = null; val a1: FEATURE_CAR_KEY = null; val a2: FEATURE_HOME_KEY = null; val a3: DigitalKeys = null; val a4: CarKeys = null; val a5: VehicleKeys = null; val a6: DigitalKeyManager = null; val a7: CarKeyManager = null; val a8: DigitalKeyService = null; val a9: DoorAccessManager = null; val a10: AccessControlManager = null; val a11: PresentmentSession = null; val a12: DigitalKeyException = null; val a13: CarKeyException = null; val a14: keyFob = null; val a15: digitalKey = null; val a16: carKey = null; val a17: homeKey = null; val a18: accessCard = null; val a19: doorKey = null; val a20: unlockCar = null; val a21: lockCar = null; val a22: startCar = null; val a23: shareDigitalKey = null; val a24: provisionKey = null; val a25: remoteStart = null; val a26: passiveUnlock = null; val a27: expressMode = null; val a28: ExpressMode = null; val a29: tapToUnlock = null; val a30: key = null; val a31: unlock = null; val a32: access = null; val a33: presentment = null; val a34: credential = null; val a35: vehicle = null; val a36: owner = null; val a37: badge = null; val a38: reader = null; val a39: android = null; val a40: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun digitalkey414JsSwiftGroovyObjc() {
        // v0.1.414 digital key audit: JS window dyes as before and DigitalKey stays plain, Swift DigitalKey stays plain, Groovy unlockVehicle dyes, ObjC DigitalKey stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = DigitalKey; const a1 = CarKey; const a2 = FEATURE_DIGITAL_KEY; const a3 = key; const a4 = unlock; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = DigitalKey; const a1 = CarKey; const a2 = FEATURE_DIGITAL_KEY; const a3 = key; const a4 = unlock; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = DigitalKey; const a1 = CarKey; const a2 = FEATURE_DIGITAL_KEY; const a3 = key; const a4 = unlock; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = DigitalKey; const a1 = CarKey; const a2 = FEATURE_DIGITAL_KEY; const a3 = key; const a4 = unlock; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: DigitalKey = x; let a1: CarKey = x; let a2: FEATURE_DIGITAL_KEY = x; let a3: key = x; let a4: unlock = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: DigitalKey = x; let a1: CarKey = x; let a2: FEATURE_DIGITAL_KEY = x; let a3: key = x; let a4: unlock = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: DigitalKey = x; let a1: CarKey = x; let a2: FEATURE_DIGITAL_KEY = x; let a3: key = x; let a4: unlock = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: DigitalKey = x; let a1: CarKey = x; let a2: FEATURE_DIGITAL_KEY = x; let a3: key = x; let a4: unlock = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: DigitalKey = x; var a1: CarKey = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: key = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DigitalKey = x; var a1: CarKey = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: key = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: DigitalKey = x; var a1: CarKey = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: key = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DigitalKey = x; var a1: CarKey = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: key = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("IdentityCredentialStore", "null", "IdentityCredential", "null", "PresentationSession", "null", "DigitalCredential", "null", "GetDigitalCredentialOption", "null", "WalletObjectsClient", "null", "GenericObject", "null", "PassObject", "null", "remoteLock", "null", "DigitalKey", "null", "CarKey", "null", "DigitalCarKey", "null", "VehicleKey", "null", "HomeKey", "null", "HotelKey", "null", "AccessKey", "null", "AccessCard", "null", "DoorKey", "null", "KeyFob", "null", "ScooterKey", "null", "CorporateBadge", "null", "CampusId", "null", "DigitalKeyProfile", "null", "EntitlementProfile", "null", "OwnerDevice", "null", "FriendDevice", "null", "CarAnchor", "null", "DigitalKeyApplet", "null", "AccessCredential", "null", "AccessDocument", "null", "RevocationDocument", "null", "CredentialIssuer", "null", "AccessManager", "null", "SecureElementPass", "null", "SharingInvitation", "null", "KeyTrackingServer", "null", "PresentmentModel", "null", "PresentmentSource", "null", "SimplePresentmentSource", "null", "PresentmentMechanism", "null", "CredentialPresentmentData", "null", "CredentialPresentmentSelection", "null", "DocumentStore", "null", "DocumentTypeRepository", "null", "MdocCredential", "null", "SdJwtVcCredential", "null", "CredentialManagerPresentmentActivity", "null", "PresentmentCanceled", "null", "PresentmentTimeout", "null", "Aliro", "null", "SetAliroReaderConfig", "null", "ClearAliroReaderConfig", "null", "lockVehicle", "null", "unlockVehicle", "null", "startVehicle", "null", "shareCarKey", "null", "revokeKey", "null", "suspendDigitalKey", "null", "terminateDigitalKey", "null", "provisionDigitalKey", "null", "pairVehicle", "null", "ownerPairing", "null", "passiveEntry", "null", "passiveStart", "null", "keySharing", "null", "createDigitalKey", "null", "addCarKey", "null", "getDigitalKey", "null", "deleteDigitalKey", "null", "isDigitalKeySupported", "null", "hasDigitalKey", "null", "unlockDoor", "null", "lockDoor", "null", "openTrunk", "null", "remoteUnlock", "null", "revokeDigitalKey", "null", "presentCredential", "null", "startPresentment", "null", "digitalCredentialsPresentment", "null", "DIGITAL_KEY", "null", "CAR_KEY", "null", "HOME_KEY", "null", "HOTEL_KEY", "null", "ACCESS_KEY", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; PresentationSession a2 = null; DigitalCredential a3 = null; GetDigitalCredentialOption a4 = null; WalletObjectsClient a5 = null; GenericObject a6 = null; PassObject a7 = null; remoteLock a8 = null; DigitalKey a9 = null; CarKey a10 = null; DigitalCarKey a11 = null; VehicleKey a12 = null; HomeKey a13 = null; HotelKey a14 = null; AccessKey a15 = null; AccessCard a16 = null; DoorKey a17 = null; KeyFob a18 = null; ScooterKey a19 = null; CorporateBadge a20 = null; CampusId a21 = null; DigitalKeyProfile a22 = null; EntitlementProfile a23 = null; OwnerDevice a24 = null; FriendDevice a25 = null; CarAnchor a26 = null; DigitalKeyApplet a27 = null; AccessCredential a28 = null; AccessDocument a29 = null; RevocationDocument a30 = null; CredentialIssuer a31 = null; AccessManager a32 = null; SecureElementPass a33 = null; SharingInvitation a34 = null; KeyTrackingServer a35 = null; PresentmentModel a36 = null; PresentmentSource a37 = null; SimplePresentmentSource a38 = null; PresentmentMechanism a39 = null; CredentialPresentmentData a40 = null; CredentialPresentmentSelection a41 = null; DocumentStore a42 = null; DocumentTypeRepository a43 = null; MdocCredential a44 = null; SdJwtVcCredential a45 = null; CredentialManagerPresentmentActivity a46 = null; PresentmentCanceled a47 = null; PresentmentTimeout a48 = null; Aliro a49 = null; SetAliroReaderConfig a50 = null; ClearAliroReaderConfig a51 = null; lockVehicle a52 = null; unlockVehicle a53 = null; startVehicle a54 = null; shareCarKey a55 = null; revokeKey a56 = null; suspendDigitalKey a57 = null; terminateDigitalKey a58 = null; provisionDigitalKey a59 = null; pairVehicle a60 = null; ownerPairing a61 = null; passiveEntry a62 = null; passiveStart a63 = null; keySharing a64 = null; createDigitalKey a65 = null; addCarKey a66 = null; getDigitalKey a67 = null; deleteDigitalKey a68 = null; isDigitalKeySupported a69 = null; hasDigitalKey a70 = null; unlockDoor a71 = null; lockDoor a72 = null; openTrunk a73 = null; remoteUnlock a74 = null; revokeDigitalKey a75 = null; presentCredential a76 = null; startPresentment a77 = null; digitalCredentialsPresentment a78 = null; DIGITAL_KEY a79 = null; CAR_KEY a80 = null; HOME_KEY a81 = null; HOTEL_KEY a82 = null; ACCESS_KEY a83 = null; key a84 = null; unlock a85 = null; access a86 = null; presentment a87 = null; credential a88 = null; vehicle a89 = null; owner a90 = null; badge a91 = null; reader a92 = null; lock a93 = null; android a94 = null; androidx a95 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; PresentationSession a2 = null; DigitalCredential a3 = null; GetDigitalCredentialOption a4 = null; WalletObjectsClient a5 = null; GenericObject a6 = null; PassObject a7 = null; remoteLock a8 = null; DigitalKey a9 = null; CarKey a10 = null; DigitalCarKey a11 = null; VehicleKey a12 = null; HomeKey a13 = null; HotelKey a14 = null; AccessKey a15 = null; AccessCard a16 = null; DoorKey a17 = null; KeyFob a18 = null; ScooterKey a19 = null; CorporateBadge a20 = null; CampusId a21 = null; DigitalKeyProfile a22 = null; EntitlementProfile a23 = null; OwnerDevice a24 = null; FriendDevice a25 = null; CarAnchor a26 = null; DigitalKeyApplet a27 = null; AccessCredential a28 = null; AccessDocument a29 = null; RevocationDocument a30 = null; CredentialIssuer a31 = null; AccessManager a32 = null; SecureElementPass a33 = null; SharingInvitation a34 = null; KeyTrackingServer a35 = null; PresentmentModel a36 = null; PresentmentSource a37 = null; SimplePresentmentSource a38 = null; PresentmentMechanism a39 = null; CredentialPresentmentData a40 = null; CredentialPresentmentSelection a41 = null; DocumentStore a42 = null; DocumentTypeRepository a43 = null; MdocCredential a44 = null; SdJwtVcCredential a45 = null; CredentialManagerPresentmentActivity a46 = null; PresentmentCanceled a47 = null; PresentmentTimeout a48 = null; Aliro a49 = null; SetAliroReaderConfig a50 = null; ClearAliroReaderConfig a51 = null; lockVehicle a52 = null; unlockVehicle a53 = null; startVehicle a54 = null; shareCarKey a55 = null; revokeKey a56 = null; suspendDigitalKey a57 = null; terminateDigitalKey a58 = null; provisionDigitalKey a59 = null; pairVehicle a60 = null; ownerPairing a61 = null; passiveEntry a62 = null; passiveStart a63 = null; keySharing a64 = null; createDigitalKey a65 = null; addCarKey a66 = null; getDigitalKey a67 = null; deleteDigitalKey a68 = null; isDigitalKeySupported a69 = null; hasDigitalKey a70 = null; unlockDoor a71 = null; lockDoor a72 = null; openTrunk a73 = null; remoteUnlock a74 = null; revokeDigitalKey a75 = null; presentCredential a76 = null; startPresentment a77 = null; digitalCredentialsPresentment a78 = null; DIGITAL_KEY a79 = null; CAR_KEY a80 = null; HOME_KEY a81 = null; HOTEL_KEY a82 = null; ACCESS_KEY a83 = null; key a84 = null; unlock a85 = null; access a86 = null; presentment a87 = null; credential a88 = null; vehicle a89 = null; owner a90 = null; badge a91 = null; reader a92 = null; lock a93 = null; android a94 = null; androidx a95 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("FEATURE_DIGITAL_KEY a0 = null; FEATURE_CAR_KEY a1 = null; FEATURE_HOME_KEY a2 = null; DigitalKeys a3 = null; CarKeys a4 = null; VehicleKeys a5 = null; DigitalKeyManager a6 = null; CarKeyManager a7 = null; DigitalKeyService a8 = null; DoorAccessManager a9 = null; AccessControlManager a10 = null; PresentmentSession a11 = null; DigitalKeyException a12 = null; CarKeyException a13 = null; keyFob a14 = null; digitalKey a15 = null; carKey a16 = null; homeKey a17 = null; accessCard a18 = null; doorKey a19 = null; unlockCar a20 = null; lockCar a21 = null; startCar a22 = null; shareDigitalKey a23 = null; provisionKey a24 = null; remoteStart a25 = null; passiveUnlock a26 = null; expressMode a27 = null; ExpressMode a28 = null; tapToUnlock a29 = null; key a30 = null; unlock a31 = null; access a32 = null; presentment a33 = null; credential a34 = null; vehicle a35 = null; owner a36 = null; badge a37 = null; reader a38 = null; android a39 = null; androidx a40 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FEATURE_DIGITAL_KEY a0 = null; FEATURE_CAR_KEY a1 = null; FEATURE_HOME_KEY a2 = null; DigitalKeys a3 = null; CarKeys a4 = null; VehicleKeys a5 = null; DigitalKeyManager a6 = null; CarKeyManager a7 = null; DigitalKeyService a8 = null; DoorAccessManager a9 = null; AccessControlManager a10 = null; PresentmentSession a11 = null; DigitalKeyException a12 = null; CarKeyException a13 = null; keyFob a14 = null; digitalKey a15 = null; carKey a16 = null; homeKey a17 = null; accessCard a18 = null; doorKey a19 = null; unlockCar a20 = null; lockCar a21 = null; startCar a22 = null; shareDigitalKey a23 = null; provisionKey a24 = null; remoteStart a25 = null; passiveUnlock a26 = null; expressMode a27 = null; ExpressMode a28 = null; tapToUnlock a29 = null; key a30 = null; unlock a31 = null; access a32 = null; presentment a33 = null; credential a34 = null; vehicle a35 = null; owner a36 = null; badge a37 = null; reader a38 = null; android a39 = null; androidx a40 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("DigitalKey *a0 = nil; CarKey *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; key *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("DigitalKey *a0 = nil; CarKey *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; key *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("DigitalKey *a0 = nil; CarKey *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; key *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("DigitalKey *a0 = nil; CarKey *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; key *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun digitalkey414DartCsHtmlPythonConfirm() {
        // v0.1.414 digital key audit: Dart ImagePicker dyes as before and DigitalKey stays plain, C# FileOpenPicker dyes as before; HTML data-digitalkey and digitalkey dye as before, Python DigitalKey stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: DigitalKey = x; var a1: CarKey = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: key = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DigitalKey = x; var a1: CarKey = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: key = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: DigitalKey = x; var a1: CarKey = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: key = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DigitalKey = x; var a1: CarKey = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: key = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("DigitalKey a0 = null; CarKey a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; key a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("DigitalKey a0 = null; CarKey a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; key a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("DigitalKey a0 = null; CarKey a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; key a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("DigitalKey a0 = null; CarKey a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; key a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-digitalkey", "digitalkey", "</div", "<script", "</script"),
            keywords("<div data-digitalkey=\"secret\" digitalkey=\"x\"></div><script>const a = key;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-digitalkey=\"secret\" digitalkey=\"x\"></div><script>const a = key;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-digitalkey", "digitalkey", "</div", "<script", "</script"),
            keywords("<div data-digitalkey=\"secret\" digitalkey=\"x\"></div><script>const a = key;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-digitalkey=\"secret\" digitalkey=\"x\"></div><script>const a = key;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = DigitalKey\nb = CarKey\nc = key\nd = unlock\ne = IdentityCredentialStore\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DigitalKey\nb = CarKey\nc = key\nd = unlock\ne = IdentityCredentialStore\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = DigitalKey\nb = CarKey\nc = key\nd = unlock\ne = IdentityCredentialStore\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DigitalKey\nb = CarKey\nc = key\nd = unlock\ne = IdentityCredentialStore\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: DigitalKeyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DigitalKeyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 414\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 414\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 414\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 414\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DigitalKeyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DigitalKeyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 414; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 414; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 414\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 414\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 414\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 414\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 414; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 414; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 414; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 414; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf("SELECT", "FROM", "WHERE", "TRUE"),
            keywords("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf<String>(),
            strings("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf("printf"),
            keywords("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("\"x\""),
            strings("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("a", "color", "@media", "a", "color"),
            keywords("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: DigitalKeyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DigitalKeyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 414\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 414\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 414\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 414\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DigitalKeyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DigitalKeyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 414; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 414; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 414\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 414\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 414\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 414\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 414; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 414; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 414; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 414; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf("SELECT", "FROM", "WHERE", "TRUE"),
            keywords("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf<String>(),
            strings("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf("printf"),
            keywords("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("\"x\""),
            strings("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("a", "color", "@media", "a", "color"),
            keywords("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf<String>(),
            strings("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("true"),
            keywords("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("\"label\"", "\"x\"", "\"flag\""),
            strings("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("<config", "label", "</config"),
            keywords("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("**bold**"),
            keywords("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf<String>(),
            strings("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf("--- a/src/Main.kt", "+++ b/src/Main.kt"),
            keywords("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf<String>(),
            strings("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf<String>(),
            strings("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("DigitalKeyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DigitalKeyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf<String>(),
            strings("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("true"),
            keywords("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("\"label\"", "\"x\"", "\"flag\""),
            strings("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("<config", "label", "</config"),
            keywords("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("**bold**"),
            keywords("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf<String>(),
            strings("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf("--- a/src/Main.kt", "+++ b/src/Main.kt"),
            keywords("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf<String>(),
            strings("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf<String>(),
            strings("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("DigitalKeyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DigitalKeyScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
