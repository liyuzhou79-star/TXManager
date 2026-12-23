package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageLocDeepTest: locdeep audit tests
 * in v0.1.438 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageLocDeepTest {

    @Test
    fun locdeep438KotlinJavaScala() {
        // v0.1.438 locdeep audit: Kotlin getCurrentLocation and requestLocationUpdates, Java getCurrentLocation, Scala getCurrentLocation, LocationManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "LocationManager", "val", "Location", "val", "LocationListener", "val", "LocationRequest", "val", "LocationCallback", "val", "LocationResult", "val", "Geocoder", "val", "Address", "val", "Criteria", "val", "GnssStatus", "val", "GnssMeasurementsEvent", "val", "FusedLocationProviderClient", "val", "Geofence", "val", "GeofencingClient", "val", "GeofencingRequest", "val", "ActivityRecognitionClient", "val", "LocationServices", "val", "Priority", "val", "GeofencingEvent", "val", "GeofenceStatusCodes", "val", "addGeofences", "val", "removeGeofences", "val", "LocationSettingsRequest", "val", "LocationSettingsResponse", "val", "LocationSettingsStates", "val", "CurrentLocationRequest", "val", "LastLocationRequest", "val", "getCurrentLocation", "val", "getLastLocation", "val", "requestLocationUpdates", "val", "removeLocationUpdates", "val", "flushLocations", "val", "setMockMode", "val", "setMockLocation", "val", "LocationAvailability", "val", "getLastKnownLocation", "val", "requestSingleUpdate", "val", "getBestProvider", "val", "isProviderEnabled", "val", "registerGnssStatusCallback", "val", "unregisterGnssStatusCallback", "val", "registerGnssMeasurementsCallback", "val", "getGnssYearOfHardware", "val", "getGnssHardwareModelName", "val", "getGnssCapabilities", "val", "GnssCapabilities", "val", "GnssMeasurement", "val", "GnssClock", "val", "GnssNavigationMessage", "val", "OnNmeaMessageListener", "val", "addNmeaListener", "val", "removeNmeaListener", "val", "LocationProvider", "val", "GpsStatus", "val", "GpsSatellite", "val", "getLatitude", "val", "getLongitude", "val", "getAltitude", "val", "getSpeed", "val", "getBearing", "val", "getAccuracy", "val", "distanceTo", "val", "bearingTo", "val", "getElapsedRealtimeNanos", "val", "getVerticalAccuracyMeters", "val", "getSpeedAccuracyMetersPerSecond", "val", "getBearingAccuracyDegrees", "val", "isMock", "val", "GPS_PROVIDER", "val", "NETWORK_PROVIDER", "val", "PASSIVE_PROVIDER", "val", "FUSED_PROVIDER", "val", "PROVIDERS_CHANGED_ACTION", "val", "MODE_CHANGED_ACTION", "val", "EXTRA_LOCATION_ENABLED", "val", "KEY_LOCATION_CHANGED", "val", "KEY_PROVIDER_ENABLED", "val", "KEY_PROXIMITY_ENTERING", "val", "getFromLocation", "val", "getFromLocationName", "val", "GeocodeListener", "val", "onLocationChanged", "val", "onProviderEnabled", "val", "onProviderDisabled", "val", "onStatusChanged", "val", "onFlushComplete", "val", "onLocationResult", "val", "onLocationAvailability", "val", "PRIORITY_HIGH_ACCURACY", "val", "PRIORITY_BALANCED_POWER_ACCURACY", "val", "PRIORITY_LOW_POWER", "val", "PRIORITY_PASSIVE", "val", "setIntervalMillis", "val", "setMinUpdateIntervalMillis", "val", "setMaxUpdateDelayMillis", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: LocationManager = x; val a1: Location = x; val a2: LocationListener = x; val a3: LocationRequest = x; val a4: LocationCallback = x; val a5: LocationResult = x; val a6: Geocoder = x; val a7: Address = x; val a8: Criteria = x; val a9: GnssStatus = x; val a10: GnssMeasurementsEvent = x; val a11: FusedLocationProviderClient = x; val a12: Geofence = x; val a13: GeofencingClient = x; val a14: GeofencingRequest = x; val a15: ActivityRecognitionClient = x; val a16: LocationServices = x; val a17: Priority = x; val a18: GeofencingEvent = x; val a19: GeofenceStatusCodes = x; val a20: addGeofences = x; val a21: removeGeofences = x; val a22: LocationSettingsRequest = x; val a23: LocationSettingsResponse = x; val a24: LocationSettingsStates = x; val a25: CurrentLocationRequest = x; val a26: LastLocationRequest = x; val a27: getCurrentLocation = x; val a28: getLastLocation = x; val a29: requestLocationUpdates = x; val a30: removeLocationUpdates = x; val a31: flushLocations = x; val a32: setMockMode = x; val a33: setMockLocation = x; val a34: LocationAvailability = x; val a35: getLastKnownLocation = x; val a36: requestSingleUpdate = x; val a37: getBestProvider = x; val a38: isProviderEnabled = x; val a39: registerGnssStatusCallback = x; val a40: unregisterGnssStatusCallback = x; val a41: registerGnssMeasurementsCallback = x; val a42: getGnssYearOfHardware = x; val a43: getGnssHardwareModelName = x; val a44: getGnssCapabilities = x; val a45: GnssCapabilities = x; val a46: GnssMeasurement = x; val a47: GnssClock = x; val a48: GnssNavigationMessage = x; val a49: OnNmeaMessageListener = x; val a50: addNmeaListener = x; val a51: removeNmeaListener = x; val a52: LocationProvider = x; val a53: GpsStatus = x; val a54: GpsSatellite = x; val a55: getLatitude = x; val a56: getLongitude = x; val a57: getAltitude = x; val a58: getSpeed = x; val a59: getBearing = x; val a60: getAccuracy = x; val a61: distanceTo = x; val a62: bearingTo = x; val a63: getElapsedRealtimeNanos = x; val a64: getVerticalAccuracyMeters = x; val a65: getSpeedAccuracyMetersPerSecond = x; val a66: getBearingAccuracyDegrees = x; val a67: isMock = x; val a68: GPS_PROVIDER = x; val a69: NETWORK_PROVIDER = x; val a70: PASSIVE_PROVIDER = x; val a71: FUSED_PROVIDER = x; val a72: PROVIDERS_CHANGED_ACTION = x; val a73: MODE_CHANGED_ACTION = x; val a74: EXTRA_LOCATION_ENABLED = x; val a75: KEY_LOCATION_CHANGED = x; val a76: KEY_PROVIDER_ENABLED = x; val a77: KEY_PROXIMITY_ENTERING = x; val a78: getFromLocation = x; val a79: getFromLocationName = x; val a80: GeocodeListener = x; val a81: onLocationChanged = x; val a82: onProviderEnabled = x; val a83: onProviderDisabled = x; val a84: onStatusChanged = x; val a85: onFlushComplete = x; val a86: onLocationResult = x; val a87: onLocationAvailability = x; val a88: PRIORITY_HIGH_ACCURACY = x; val a89: PRIORITY_BALANCED_POWER_ACCURACY = x; val a90: PRIORITY_LOW_POWER = x; val a91: PRIORITY_PASSIVE = x; val a92: setIntervalMillis = x; val a93: setMinUpdateIntervalMillis = x; val a94: setMaxUpdateDelayMillis = x; val a95: location = x; val a96: gps = x; val a97: latitude = x; val a98: longitude = x; val a99: android = x; val a100: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: LocationManager = x; val a1: Location = x; val a2: LocationListener = x; val a3: LocationRequest = x; val a4: LocationCallback = x; val a5: LocationResult = x; val a6: Geocoder = x; val a7: Address = x; val a8: Criteria = x; val a9: GnssStatus = x; val a10: GnssMeasurementsEvent = x; val a11: FusedLocationProviderClient = x; val a12: Geofence = x; val a13: GeofencingClient = x; val a14: GeofencingRequest = x; val a15: ActivityRecognitionClient = x; val a16: LocationServices = x; val a17: Priority = x; val a18: GeofencingEvent = x; val a19: GeofenceStatusCodes = x; val a20: addGeofences = x; val a21: removeGeofences = x; val a22: LocationSettingsRequest = x; val a23: LocationSettingsResponse = x; val a24: LocationSettingsStates = x; val a25: CurrentLocationRequest = x; val a26: LastLocationRequest = x; val a27: getCurrentLocation = x; val a28: getLastLocation = x; val a29: requestLocationUpdates = x; val a30: removeLocationUpdates = x; val a31: flushLocations = x; val a32: setMockMode = x; val a33: setMockLocation = x; val a34: LocationAvailability = x; val a35: getLastKnownLocation = x; val a36: requestSingleUpdate = x; val a37: getBestProvider = x; val a38: isProviderEnabled = x; val a39: registerGnssStatusCallback = x; val a40: unregisterGnssStatusCallback = x; val a41: registerGnssMeasurementsCallback = x; val a42: getGnssYearOfHardware = x; val a43: getGnssHardwareModelName = x; val a44: getGnssCapabilities = x; val a45: GnssCapabilities = x; val a46: GnssMeasurement = x; val a47: GnssClock = x; val a48: GnssNavigationMessage = x; val a49: OnNmeaMessageListener = x; val a50: addNmeaListener = x; val a51: removeNmeaListener = x; val a52: LocationProvider = x; val a53: GpsStatus = x; val a54: GpsSatellite = x; val a55: getLatitude = x; val a56: getLongitude = x; val a57: getAltitude = x; val a58: getSpeed = x; val a59: getBearing = x; val a60: getAccuracy = x; val a61: distanceTo = x; val a62: bearingTo = x; val a63: getElapsedRealtimeNanos = x; val a64: getVerticalAccuracyMeters = x; val a65: getSpeedAccuracyMetersPerSecond = x; val a66: getBearingAccuracyDegrees = x; val a67: isMock = x; val a68: GPS_PROVIDER = x; val a69: NETWORK_PROVIDER = x; val a70: PASSIVE_PROVIDER = x; val a71: FUSED_PROVIDER = x; val a72: PROVIDERS_CHANGED_ACTION = x; val a73: MODE_CHANGED_ACTION = x; val a74: EXTRA_LOCATION_ENABLED = x; val a75: KEY_LOCATION_CHANGED = x; val a76: KEY_PROVIDER_ENABLED = x; val a77: KEY_PROXIMITY_ENTERING = x; val a78: getFromLocation = x; val a79: getFromLocationName = x; val a80: GeocodeListener = x; val a81: onLocationChanged = x; val a82: onProviderEnabled = x; val a83: onProviderDisabled = x; val a84: onStatusChanged = x; val a85: onFlushComplete = x; val a86: onLocationResult = x; val a87: onLocationAvailability = x; val a88: PRIORITY_HIGH_ACCURACY = x; val a89: PRIORITY_BALANCED_POWER_ACCURACY = x; val a90: PRIORITY_LOW_POWER = x; val a91: PRIORITY_PASSIVE = x; val a92: setIntervalMillis = x; val a93: setMinUpdateIntervalMillis = x; val a94: setMaxUpdateDelayMillis = x; val a95: location = x; val a96: gps = x; val a97: latitude = x; val a98: longitude = x; val a99: android = x; val a100: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: location = x; val a1: gps = x; val a2: latitude = x; val a3: longitude = x; val a4: altitude = x; val a5: speed = x; val a6: bearing = x; val a7: accuracy = x; val a8: provider = x; val a9: satellite = x; val a10: geofence = x; val a11: geocoder = x; val a12: android = x; val a13: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: location = x; val a1: gps = x; val a2: latitude = x; val a3: longitude = x; val a4: altitude = x; val a5: speed = x; val a6: bearing = x; val a7: accuracy = x; val a8: provider = x; val a9: satellite = x; val a10: geofence = x; val a11: geocoder = x; val a12: android = x; val a13: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("LocationManager", "null", "Location", "null", "LocationListener", "null", "LocationRequest", "null", "LocationCallback", "null", "LocationResult", "null", "Geocoder", "null", "Address", "null", "Criteria", "null", "GnssStatus", "null", "GnssMeasurementsEvent", "null", "FusedLocationProviderClient", "null", "Geofence", "null", "GeofencingClient", "null", "GeofencingRequest", "null", "ActivityRecognitionClient", "null", "LocationServices", "null", "Priority", "null", "GeofencingEvent", "null", "GeofenceStatusCodes", "null", "addGeofences", "null", "removeGeofences", "null", "LocationSettingsRequest", "null", "LocationSettingsResponse", "null", "LocationSettingsStates", "null", "CurrentLocationRequest", "null", "LastLocationRequest", "null", "getCurrentLocation", "null", "getLastLocation", "null", "requestLocationUpdates", "null", "removeLocationUpdates", "null", "flushLocations", "null", "setMockMode", "null", "setMockLocation", "null", "LocationAvailability", "null", "getLastKnownLocation", "null", "requestSingleUpdate", "null", "getBestProvider", "null", "isProviderEnabled", "null", "registerGnssStatusCallback", "null", "unregisterGnssStatusCallback", "null", "registerGnssMeasurementsCallback", "null", "getGnssYearOfHardware", "null", "getGnssHardwareModelName", "null", "getGnssCapabilities", "null", "GnssCapabilities", "null", "GnssMeasurement", "null", "GnssClock", "null", "GnssNavigationMessage", "null", "OnNmeaMessageListener", "null", "addNmeaListener", "null", "removeNmeaListener", "null", "LocationProvider", "null", "GpsStatus", "null", "GpsSatellite", "null", "getLatitude", "null", "getLongitude", "null", "getAltitude", "null", "getSpeed", "null", "getBearing", "null", "getAccuracy", "null", "distanceTo", "null", "bearingTo", "null", "getElapsedRealtimeNanos", "null", "getVerticalAccuracyMeters", "null", "getSpeedAccuracyMetersPerSecond", "null", "getBearingAccuracyDegrees", "null", "isMock", "null", "GPS_PROVIDER", "null", "NETWORK_PROVIDER", "null", "PASSIVE_PROVIDER", "null", "FUSED_PROVIDER", "null", "PROVIDERS_CHANGED_ACTION", "null", "MODE_CHANGED_ACTION", "null", "EXTRA_LOCATION_ENABLED", "null", "KEY_LOCATION_CHANGED", "null", "KEY_PROVIDER_ENABLED", "null", "KEY_PROXIMITY_ENTERING", "null", "getFromLocation", "null", "getFromLocationName", "null", "GeocodeListener", "null", "onLocationChanged", "null", "onProviderEnabled", "null", "onProviderDisabled", "null", "onStatusChanged", "null", "onFlushComplete", "null", "onLocationResult", "null", "onLocationAvailability", "null", "PRIORITY_HIGH_ACCURACY", "null", "PRIORITY_BALANCED_POWER_ACCURACY", "null", "PRIORITY_LOW_POWER", "null", "PRIORITY_PASSIVE", "null", "setIntervalMillis", "null", "setMinUpdateIntervalMillis", "null", "setMaxUpdateDelayMillis", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("LocationManager a0 = null; Location a1 = null; LocationListener a2 = null; LocationRequest a3 = null; LocationCallback a4 = null; LocationResult a5 = null; Geocoder a6 = null; Address a7 = null; Criteria a8 = null; GnssStatus a9 = null; GnssMeasurementsEvent a10 = null; FusedLocationProviderClient a11 = null; Geofence a12 = null; GeofencingClient a13 = null; GeofencingRequest a14 = null; ActivityRecognitionClient a15 = null; LocationServices a16 = null; Priority a17 = null; GeofencingEvent a18 = null; GeofenceStatusCodes a19 = null; addGeofences a20 = null; removeGeofences a21 = null; LocationSettingsRequest a22 = null; LocationSettingsResponse a23 = null; LocationSettingsStates a24 = null; CurrentLocationRequest a25 = null; LastLocationRequest a26 = null; getCurrentLocation a27 = null; getLastLocation a28 = null; requestLocationUpdates a29 = null; removeLocationUpdates a30 = null; flushLocations a31 = null; setMockMode a32 = null; setMockLocation a33 = null; LocationAvailability a34 = null; getLastKnownLocation a35 = null; requestSingleUpdate a36 = null; getBestProvider a37 = null; isProviderEnabled a38 = null; registerGnssStatusCallback a39 = null; unregisterGnssStatusCallback a40 = null; registerGnssMeasurementsCallback a41 = null; getGnssYearOfHardware a42 = null; getGnssHardwareModelName a43 = null; getGnssCapabilities a44 = null; GnssCapabilities a45 = null; GnssMeasurement a46 = null; GnssClock a47 = null; GnssNavigationMessage a48 = null; OnNmeaMessageListener a49 = null; addNmeaListener a50 = null; removeNmeaListener a51 = null; LocationProvider a52 = null; GpsStatus a53 = null; GpsSatellite a54 = null; getLatitude a55 = null; getLongitude a56 = null; getAltitude a57 = null; getSpeed a58 = null; getBearing a59 = null; getAccuracy a60 = null; distanceTo a61 = null; bearingTo a62 = null; getElapsedRealtimeNanos a63 = null; getVerticalAccuracyMeters a64 = null; getSpeedAccuracyMetersPerSecond a65 = null; getBearingAccuracyDegrees a66 = null; isMock a67 = null; GPS_PROVIDER a68 = null; NETWORK_PROVIDER a69 = null; PASSIVE_PROVIDER a70 = null; FUSED_PROVIDER a71 = null; PROVIDERS_CHANGED_ACTION a72 = null; MODE_CHANGED_ACTION a73 = null; EXTRA_LOCATION_ENABLED a74 = null; KEY_LOCATION_CHANGED a75 = null; KEY_PROVIDER_ENABLED a76 = null; KEY_PROXIMITY_ENTERING a77 = null; getFromLocation a78 = null; getFromLocationName a79 = null; GeocodeListener a80 = null; onLocationChanged a81 = null; onProviderEnabled a82 = null; onProviderDisabled a83 = null; onStatusChanged a84 = null; onFlushComplete a85 = null; onLocationResult a86 = null; onLocationAvailability a87 = null; PRIORITY_HIGH_ACCURACY a88 = null; PRIORITY_BALANCED_POWER_ACCURACY a89 = null; PRIORITY_LOW_POWER a90 = null; PRIORITY_PASSIVE a91 = null; setIntervalMillis a92 = null; setMinUpdateIntervalMillis a93 = null; setMaxUpdateDelayMillis a94 = null; location a95 = null; gps a96 = null; latitude a97 = null; longitude a98 = null; android a99 = null; androidx a100 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("LocationManager a0 = null; Location a1 = null; LocationListener a2 = null; LocationRequest a3 = null; LocationCallback a4 = null; LocationResult a5 = null; Geocoder a6 = null; Address a7 = null; Criteria a8 = null; GnssStatus a9 = null; GnssMeasurementsEvent a10 = null; FusedLocationProviderClient a11 = null; Geofence a12 = null; GeofencingClient a13 = null; GeofencingRequest a14 = null; ActivityRecognitionClient a15 = null; LocationServices a16 = null; Priority a17 = null; GeofencingEvent a18 = null; GeofenceStatusCodes a19 = null; addGeofences a20 = null; removeGeofences a21 = null; LocationSettingsRequest a22 = null; LocationSettingsResponse a23 = null; LocationSettingsStates a24 = null; CurrentLocationRequest a25 = null; LastLocationRequest a26 = null; getCurrentLocation a27 = null; getLastLocation a28 = null; requestLocationUpdates a29 = null; removeLocationUpdates a30 = null; flushLocations a31 = null; setMockMode a32 = null; setMockLocation a33 = null; LocationAvailability a34 = null; getLastKnownLocation a35 = null; requestSingleUpdate a36 = null; getBestProvider a37 = null; isProviderEnabled a38 = null; registerGnssStatusCallback a39 = null; unregisterGnssStatusCallback a40 = null; registerGnssMeasurementsCallback a41 = null; getGnssYearOfHardware a42 = null; getGnssHardwareModelName a43 = null; getGnssCapabilities a44 = null; GnssCapabilities a45 = null; GnssMeasurement a46 = null; GnssClock a47 = null; GnssNavigationMessage a48 = null; OnNmeaMessageListener a49 = null; addNmeaListener a50 = null; removeNmeaListener a51 = null; LocationProvider a52 = null; GpsStatus a53 = null; GpsSatellite a54 = null; getLatitude a55 = null; getLongitude a56 = null; getAltitude a57 = null; getSpeed a58 = null; getBearing a59 = null; getAccuracy a60 = null; distanceTo a61 = null; bearingTo a62 = null; getElapsedRealtimeNanos a63 = null; getVerticalAccuracyMeters a64 = null; getSpeedAccuracyMetersPerSecond a65 = null; getBearingAccuracyDegrees a66 = null; isMock a67 = null; GPS_PROVIDER a68 = null; NETWORK_PROVIDER a69 = null; PASSIVE_PROVIDER a70 = null; FUSED_PROVIDER a71 = null; PROVIDERS_CHANGED_ACTION a72 = null; MODE_CHANGED_ACTION a73 = null; EXTRA_LOCATION_ENABLED a74 = null; KEY_LOCATION_CHANGED a75 = null; KEY_PROVIDER_ENABLED a76 = null; KEY_PROXIMITY_ENTERING a77 = null; getFromLocation a78 = null; getFromLocationName a79 = null; GeocodeListener a80 = null; onLocationChanged a81 = null; onProviderEnabled a82 = null; onProviderDisabled a83 = null; onStatusChanged a84 = null; onFlushComplete a85 = null; onLocationResult a86 = null; onLocationAvailability a87 = null; PRIORITY_HIGH_ACCURACY a88 = null; PRIORITY_BALANCED_POWER_ACCURACY a89 = null; PRIORITY_LOW_POWER a90 = null; PRIORITY_PASSIVE a91 = null; setIntervalMillis a92 = null; setMinUpdateIntervalMillis a93 = null; setMaxUpdateDelayMillis a94 = null; location a95 = null; gps a96 = null; latitude a97 = null; longitude a98 = null; android a99 = null; androidx a100 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("location a0 = null; gps a1 = null; latitude a2 = null; longitude a3 = null; altitude a4 = null; speed a5 = null; bearing a6 = null; accuracy a7 = null; provider a8 = null; satellite a9 = null; geofence a10 = null; geocoder a11 = null; android a12 = null; androidx a13 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("location a0 = null; gps a1 = null; latitude a2 = null; longitude a3 = null; altitude a4 = null; speed a5 = null; bearing a6 = null; accuracy a7 = null; provider a8 = null; satellite a9 = null; geofence a10 = null; geocoder a11 = null; android a12 = null; androidx a13 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "LocationManager", "null", "val", "Location", "null", "val", "LocationListener", "null", "val", "LocationRequest", "null", "val", "LocationCallback", "null", "val", "LocationResult", "null", "val", "Geocoder", "null", "val", "Address", "null", "val", "Criteria", "null", "val", "GnssStatus", "null", "val", "GnssMeasurementsEvent", "null", "val", "FusedLocationProviderClient", "null", "val", "Geofence", "null", "val", "GeofencingClient", "null", "val", "GeofencingRequest", "null", "val", "ActivityRecognitionClient", "null", "val", "LocationServices", "null", "val", "Priority", "null", "val", "GeofencingEvent", "null", "val", "GeofenceStatusCodes", "null", "val", "addGeofences", "null", "val", "removeGeofences", "null", "val", "LocationSettingsRequest", "null", "val", "LocationSettingsResponse", "null", "val", "LocationSettingsStates", "null", "val", "CurrentLocationRequest", "null", "val", "LastLocationRequest", "null", "val", "getCurrentLocation", "null", "val", "getLastLocation", "null", "val", "requestLocationUpdates", "null", "val", "removeLocationUpdates", "null", "val", "flushLocations", "null", "val", "setMockMode", "null", "val", "setMockLocation", "null", "val", "LocationAvailability", "null", "val", "getLastKnownLocation", "null", "val", "requestSingleUpdate", "null", "val", "getBestProvider", "null", "val", "isProviderEnabled", "null", "val", "registerGnssStatusCallback", "null", "val", "unregisterGnssStatusCallback", "null", "val", "registerGnssMeasurementsCallback", "null", "val", "getGnssYearOfHardware", "null", "val", "getGnssHardwareModelName", "null", "val", "getGnssCapabilities", "null", "val", "GnssCapabilities", "null", "val", "GnssMeasurement", "null", "val", "GnssClock", "null", "val", "GnssNavigationMessage", "null", "val", "OnNmeaMessageListener", "null", "val", "addNmeaListener", "null", "val", "removeNmeaListener", "null", "val", "LocationProvider", "null", "val", "GpsStatus", "null", "val", "GpsSatellite", "null", "val", "getLatitude", "null", "val", "getLongitude", "null", "val", "getAltitude", "null", "val", "getSpeed", "null", "val", "getBearing", "null", "val", "getAccuracy", "null", "val", "distanceTo", "null", "val", "bearingTo", "null", "val", "getElapsedRealtimeNanos", "null", "val", "getVerticalAccuracyMeters", "null", "val", "getSpeedAccuracyMetersPerSecond", "null", "val", "getBearingAccuracyDegrees", "null", "val", "isMock", "null", "val", "GPS_PROVIDER", "null", "val", "NETWORK_PROVIDER", "null", "val", "PASSIVE_PROVIDER", "null", "val", "FUSED_PROVIDER", "null", "val", "PROVIDERS_CHANGED_ACTION", "null", "val", "MODE_CHANGED_ACTION", "null", "val", "EXTRA_LOCATION_ENABLED", "null", "val", "KEY_LOCATION_CHANGED", "null", "val", "KEY_PROVIDER_ENABLED", "null", "val", "KEY_PROXIMITY_ENTERING", "null", "val", "getFromLocation", "null", "val", "getFromLocationName", "null", "val", "GeocodeListener", "null", "val", "onLocationChanged", "null", "val", "onProviderEnabled", "null", "val", "onProviderDisabled", "null", "val", "onStatusChanged", "null", "val", "onFlushComplete", "null", "val", "onLocationResult", "null", "val", "onLocationAvailability", "null", "val", "PRIORITY_HIGH_ACCURACY", "null", "val", "PRIORITY_BALANCED_POWER_ACCURACY", "null", "val", "PRIORITY_LOW_POWER", "null", "val", "PRIORITY_PASSIVE", "null", "val", "setIntervalMillis", "null", "val", "setMinUpdateIntervalMillis", "null", "val", "setMaxUpdateDelayMillis", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: LocationManager = null; val a1: Location = null; val a2: LocationListener = null; val a3: LocationRequest = null; val a4: LocationCallback = null; val a5: LocationResult = null; val a6: Geocoder = null; val a7: Address = null; val a8: Criteria = null; val a9: GnssStatus = null; val a10: GnssMeasurementsEvent = null; val a11: FusedLocationProviderClient = null; val a12: Geofence = null; val a13: GeofencingClient = null; val a14: GeofencingRequest = null; val a15: ActivityRecognitionClient = null; val a16: LocationServices = null; val a17: Priority = null; val a18: GeofencingEvent = null; val a19: GeofenceStatusCodes = null; val a20: addGeofences = null; val a21: removeGeofences = null; val a22: LocationSettingsRequest = null; val a23: LocationSettingsResponse = null; val a24: LocationSettingsStates = null; val a25: CurrentLocationRequest = null; val a26: LastLocationRequest = null; val a27: getCurrentLocation = null; val a28: getLastLocation = null; val a29: requestLocationUpdates = null; val a30: removeLocationUpdates = null; val a31: flushLocations = null; val a32: setMockMode = null; val a33: setMockLocation = null; val a34: LocationAvailability = null; val a35: getLastKnownLocation = null; val a36: requestSingleUpdate = null; val a37: getBestProvider = null; val a38: isProviderEnabled = null; val a39: registerGnssStatusCallback = null; val a40: unregisterGnssStatusCallback = null; val a41: registerGnssMeasurementsCallback = null; val a42: getGnssYearOfHardware = null; val a43: getGnssHardwareModelName = null; val a44: getGnssCapabilities = null; val a45: GnssCapabilities = null; val a46: GnssMeasurement = null; val a47: GnssClock = null; val a48: GnssNavigationMessage = null; val a49: OnNmeaMessageListener = null; val a50: addNmeaListener = null; val a51: removeNmeaListener = null; val a52: LocationProvider = null; val a53: GpsStatus = null; val a54: GpsSatellite = null; val a55: getLatitude = null; val a56: getLongitude = null; val a57: getAltitude = null; val a58: getSpeed = null; val a59: getBearing = null; val a60: getAccuracy = null; val a61: distanceTo = null; val a62: bearingTo = null; val a63: getElapsedRealtimeNanos = null; val a64: getVerticalAccuracyMeters = null; val a65: getSpeedAccuracyMetersPerSecond = null; val a66: getBearingAccuracyDegrees = null; val a67: isMock = null; val a68: GPS_PROVIDER = null; val a69: NETWORK_PROVIDER = null; val a70: PASSIVE_PROVIDER = null; val a71: FUSED_PROVIDER = null; val a72: PROVIDERS_CHANGED_ACTION = null; val a73: MODE_CHANGED_ACTION = null; val a74: EXTRA_LOCATION_ENABLED = null; val a75: KEY_LOCATION_CHANGED = null; val a76: KEY_PROVIDER_ENABLED = null; val a77: KEY_PROXIMITY_ENTERING = null; val a78: getFromLocation = null; val a79: getFromLocationName = null; val a80: GeocodeListener = null; val a81: onLocationChanged = null; val a82: onProviderEnabled = null; val a83: onProviderDisabled = null; val a84: onStatusChanged = null; val a85: onFlushComplete = null; val a86: onLocationResult = null; val a87: onLocationAvailability = null; val a88: PRIORITY_HIGH_ACCURACY = null; val a89: PRIORITY_BALANCED_POWER_ACCURACY = null; val a90: PRIORITY_LOW_POWER = null; val a91: PRIORITY_PASSIVE = null; val a92: setIntervalMillis = null; val a93: setMinUpdateIntervalMillis = null; val a94: setMaxUpdateDelayMillis = null; val a95: location = null; val a96: gps = null; val a97: latitude = null; val a98: longitude = null; val a99: android = null; val a100: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: LocationManager = null; val a1: Location = null; val a2: LocationListener = null; val a3: LocationRequest = null; val a4: LocationCallback = null; val a5: LocationResult = null; val a6: Geocoder = null; val a7: Address = null; val a8: Criteria = null; val a9: GnssStatus = null; val a10: GnssMeasurementsEvent = null; val a11: FusedLocationProviderClient = null; val a12: Geofence = null; val a13: GeofencingClient = null; val a14: GeofencingRequest = null; val a15: ActivityRecognitionClient = null; val a16: LocationServices = null; val a17: Priority = null; val a18: GeofencingEvent = null; val a19: GeofenceStatusCodes = null; val a20: addGeofences = null; val a21: removeGeofences = null; val a22: LocationSettingsRequest = null; val a23: LocationSettingsResponse = null; val a24: LocationSettingsStates = null; val a25: CurrentLocationRequest = null; val a26: LastLocationRequest = null; val a27: getCurrentLocation = null; val a28: getLastLocation = null; val a29: requestLocationUpdates = null; val a30: removeLocationUpdates = null; val a31: flushLocations = null; val a32: setMockMode = null; val a33: setMockLocation = null; val a34: LocationAvailability = null; val a35: getLastKnownLocation = null; val a36: requestSingleUpdate = null; val a37: getBestProvider = null; val a38: isProviderEnabled = null; val a39: registerGnssStatusCallback = null; val a40: unregisterGnssStatusCallback = null; val a41: registerGnssMeasurementsCallback = null; val a42: getGnssYearOfHardware = null; val a43: getGnssHardwareModelName = null; val a44: getGnssCapabilities = null; val a45: GnssCapabilities = null; val a46: GnssMeasurement = null; val a47: GnssClock = null; val a48: GnssNavigationMessage = null; val a49: OnNmeaMessageListener = null; val a50: addNmeaListener = null; val a51: removeNmeaListener = null; val a52: LocationProvider = null; val a53: GpsStatus = null; val a54: GpsSatellite = null; val a55: getLatitude = null; val a56: getLongitude = null; val a57: getAltitude = null; val a58: getSpeed = null; val a59: getBearing = null; val a60: getAccuracy = null; val a61: distanceTo = null; val a62: bearingTo = null; val a63: getElapsedRealtimeNanos = null; val a64: getVerticalAccuracyMeters = null; val a65: getSpeedAccuracyMetersPerSecond = null; val a66: getBearingAccuracyDegrees = null; val a67: isMock = null; val a68: GPS_PROVIDER = null; val a69: NETWORK_PROVIDER = null; val a70: PASSIVE_PROVIDER = null; val a71: FUSED_PROVIDER = null; val a72: PROVIDERS_CHANGED_ACTION = null; val a73: MODE_CHANGED_ACTION = null; val a74: EXTRA_LOCATION_ENABLED = null; val a75: KEY_LOCATION_CHANGED = null; val a76: KEY_PROVIDER_ENABLED = null; val a77: KEY_PROXIMITY_ENTERING = null; val a78: getFromLocation = null; val a79: getFromLocationName = null; val a80: GeocodeListener = null; val a81: onLocationChanged = null; val a82: onProviderEnabled = null; val a83: onProviderDisabled = null; val a84: onStatusChanged = null; val a85: onFlushComplete = null; val a86: onLocationResult = null; val a87: onLocationAvailability = null; val a88: PRIORITY_HIGH_ACCURACY = null; val a89: PRIORITY_BALANCED_POWER_ACCURACY = null; val a90: PRIORITY_LOW_POWER = null; val a91: PRIORITY_PASSIVE = null; val a92: setIntervalMillis = null; val a93: setMinUpdateIntervalMillis = null; val a94: setMaxUpdateDelayMillis = null; val a95: location = null; val a96: gps = null; val a97: latitude = null; val a98: longitude = null; val a99: android = null; val a100: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: location = null; val a1: gps = null; val a2: latitude = null; val a3: longitude = null; val a4: altitude = null; val a5: speed = null; val a6: bearing = null; val a7: accuracy = null; val a8: provider = null; val a9: satellite = null; val a10: geofence = null; val a11: geocoder = null; val a12: android = null; val a13: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: location = null; val a1: gps = null; val a2: latitude = null; val a3: longitude = null; val a4: altitude = null; val a5: speed = null; val a6: bearing = null; val a7: accuracy = null; val a8: provider = null; val a9: satellite = null; val a10: geofence = null; val a11: geocoder = null; val a12: android = null; val a13: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun locdeep438JsSwiftGroovyObjc() {
        // v0.1.438 locdeep audit: JS getCurrentLocation stays plain and Geolocation and window dye as before, Swift CLLocationManager dyes as before, Groovy getCurrentLocation dyes, ObjC CLLocationManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "Geolocation", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = getCurrentLocation; const a1 = Geolocation; const a2 = window; const a3 = navigator; const a4 = location; const a5 = gps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getCurrentLocation; const a1 = Geolocation; const a2 = window; const a3 = navigator; const a4 = location; const a5 = gps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "Geolocation", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = getCurrentLocation; const a1 = Geolocation; const a2 = window; const a3 = navigator; const a4 = location; const a5 = gps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getCurrentLocation; const a1 = Geolocation; const a2 = window; const a3 = navigator; const a4 = location; const a5 = gps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "Geolocation", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: getCurrentLocation = x; let a1: Geolocation = x; let a2: window = x; let a3: navigator = x; let a4: location = x; let a5: gps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getCurrentLocation = x; let a1: Geolocation = x; let a2: window = x; let a3: navigator = x; let a4: location = x; let a5: gps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "Geolocation", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: getCurrentLocation = x; let a1: Geolocation = x; let a2: window = x; let a3: navigator = x; let a4: location = x; let a5: gps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getCurrentLocation = x; let a1: Geolocation = x; let a2: window = x; let a3: navigator = x; let a4: location = x; let a5: gps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CLLocationManager", "var", "CLLocation", "var", "var", "var", "let", "true"),
            keywords("var a0: CLLocationManager = x; var a1: CLLocation = x; var a2: getCurrentLocation = x; var a3: foundation = x; var a4: location = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CLLocationManager = x; var a1: CLLocation = x; var a2: getCurrentLocation = x; var a3: foundation = x; var a4: location = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CLLocationManager", "var", "CLLocation", "var", "var", "var", "let", "true"),
            keywords("var a0: CLLocationManager = x; var a1: CLLocation = x; var a2: getCurrentLocation = x; var a3: foundation = x; var a4: location = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CLLocationManager = x; var a1: CLLocation = x; var a2: getCurrentLocation = x; var a3: foundation = x; var a4: location = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("LocationManager", "null", "Location", "null", "LocationListener", "null", "LocationRequest", "null", "LocationCallback", "null", "LocationResult", "null", "Geocoder", "null", "Address", "null", "Criteria", "null", "GnssStatus", "null", "GnssMeasurementsEvent", "null", "FusedLocationProviderClient", "null", "Geofence", "null", "GeofencingClient", "null", "GeofencingRequest", "null", "ActivityRecognitionClient", "null", "LocationServices", "null", "Priority", "null", "GeofencingEvent", "null", "GeofenceStatusCodes", "null", "addGeofences", "null", "removeGeofences", "null", "LocationSettingsRequest", "null", "LocationSettingsResponse", "null", "LocationSettingsStates", "null", "CurrentLocationRequest", "null", "LastLocationRequest", "null", "getCurrentLocation", "null", "getLastLocation", "null", "requestLocationUpdates", "null", "removeLocationUpdates", "null", "flushLocations", "null", "setMockMode", "null", "setMockLocation", "null", "LocationAvailability", "null", "getLastKnownLocation", "null", "requestSingleUpdate", "null", "getBestProvider", "null", "isProviderEnabled", "null", "registerGnssStatusCallback", "null", "unregisterGnssStatusCallback", "null", "registerGnssMeasurementsCallback", "null", "getGnssYearOfHardware", "null", "getGnssHardwareModelName", "null", "getGnssCapabilities", "null", "GnssCapabilities", "null", "GnssMeasurement", "null", "GnssClock", "null", "GnssNavigationMessage", "null", "OnNmeaMessageListener", "null", "addNmeaListener", "null", "removeNmeaListener", "null", "LocationProvider", "null", "GpsStatus", "null", "GpsSatellite", "null", "getLatitude", "null", "getLongitude", "null", "getAltitude", "null", "getSpeed", "null", "getBearing", "null", "getAccuracy", "null", "distanceTo", "null", "bearingTo", "null", "getElapsedRealtimeNanos", "null", "getVerticalAccuracyMeters", "null", "getSpeedAccuracyMetersPerSecond", "null", "getBearingAccuracyDegrees", "null", "isMock", "null", "GPS_PROVIDER", "null", "NETWORK_PROVIDER", "null", "PASSIVE_PROVIDER", "null", "FUSED_PROVIDER", "null", "PROVIDERS_CHANGED_ACTION", "null", "MODE_CHANGED_ACTION", "null", "EXTRA_LOCATION_ENABLED", "null", "KEY_LOCATION_CHANGED", "null", "KEY_PROVIDER_ENABLED", "null", "KEY_PROXIMITY_ENTERING", "null", "getFromLocation", "null", "getFromLocationName", "null", "GeocodeListener", "null", "onLocationChanged", "null", "onProviderEnabled", "null", "onProviderDisabled", "null", "onStatusChanged", "null", "onFlushComplete", "null", "onLocationResult", "null", "onLocationAvailability", "null", "PRIORITY_HIGH_ACCURACY", "null", "PRIORITY_BALANCED_POWER_ACCURACY", "null", "PRIORITY_LOW_POWER", "null", "PRIORITY_PASSIVE", "null", "setIntervalMillis", "null", "setMinUpdateIntervalMillis", "null", "setMaxUpdateDelayMillis", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("LocationManager a0 = null; Location a1 = null; LocationListener a2 = null; LocationRequest a3 = null; LocationCallback a4 = null; LocationResult a5 = null; Geocoder a6 = null; Address a7 = null; Criteria a8 = null; GnssStatus a9 = null; GnssMeasurementsEvent a10 = null; FusedLocationProviderClient a11 = null; Geofence a12 = null; GeofencingClient a13 = null; GeofencingRequest a14 = null; ActivityRecognitionClient a15 = null; LocationServices a16 = null; Priority a17 = null; GeofencingEvent a18 = null; GeofenceStatusCodes a19 = null; addGeofences a20 = null; removeGeofences a21 = null; LocationSettingsRequest a22 = null; LocationSettingsResponse a23 = null; LocationSettingsStates a24 = null; CurrentLocationRequest a25 = null; LastLocationRequest a26 = null; getCurrentLocation a27 = null; getLastLocation a28 = null; requestLocationUpdates a29 = null; removeLocationUpdates a30 = null; flushLocations a31 = null; setMockMode a32 = null; setMockLocation a33 = null; LocationAvailability a34 = null; getLastKnownLocation a35 = null; requestSingleUpdate a36 = null; getBestProvider a37 = null; isProviderEnabled a38 = null; registerGnssStatusCallback a39 = null; unregisterGnssStatusCallback a40 = null; registerGnssMeasurementsCallback a41 = null; getGnssYearOfHardware a42 = null; getGnssHardwareModelName a43 = null; getGnssCapabilities a44 = null; GnssCapabilities a45 = null; GnssMeasurement a46 = null; GnssClock a47 = null; GnssNavigationMessage a48 = null; OnNmeaMessageListener a49 = null; addNmeaListener a50 = null; removeNmeaListener a51 = null; LocationProvider a52 = null; GpsStatus a53 = null; GpsSatellite a54 = null; getLatitude a55 = null; getLongitude a56 = null; getAltitude a57 = null; getSpeed a58 = null; getBearing a59 = null; getAccuracy a60 = null; distanceTo a61 = null; bearingTo a62 = null; getElapsedRealtimeNanos a63 = null; getVerticalAccuracyMeters a64 = null; getSpeedAccuracyMetersPerSecond a65 = null; getBearingAccuracyDegrees a66 = null; isMock a67 = null; GPS_PROVIDER a68 = null; NETWORK_PROVIDER a69 = null; PASSIVE_PROVIDER a70 = null; FUSED_PROVIDER a71 = null; PROVIDERS_CHANGED_ACTION a72 = null; MODE_CHANGED_ACTION a73 = null; EXTRA_LOCATION_ENABLED a74 = null; KEY_LOCATION_CHANGED a75 = null; KEY_PROVIDER_ENABLED a76 = null; KEY_PROXIMITY_ENTERING a77 = null; getFromLocation a78 = null; getFromLocationName a79 = null; GeocodeListener a80 = null; onLocationChanged a81 = null; onProviderEnabled a82 = null; onProviderDisabled a83 = null; onStatusChanged a84 = null; onFlushComplete a85 = null; onLocationResult a86 = null; onLocationAvailability a87 = null; PRIORITY_HIGH_ACCURACY a88 = null; PRIORITY_BALANCED_POWER_ACCURACY a89 = null; PRIORITY_LOW_POWER a90 = null; PRIORITY_PASSIVE a91 = null; setIntervalMillis a92 = null; setMinUpdateIntervalMillis a93 = null; setMaxUpdateDelayMillis a94 = null; location a95 = null; gps a96 = null; latitude a97 = null; longitude a98 = null; android a99 = null; androidx a100 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("LocationManager a0 = null; Location a1 = null; LocationListener a2 = null; LocationRequest a3 = null; LocationCallback a4 = null; LocationResult a5 = null; Geocoder a6 = null; Address a7 = null; Criteria a8 = null; GnssStatus a9 = null; GnssMeasurementsEvent a10 = null; FusedLocationProviderClient a11 = null; Geofence a12 = null; GeofencingClient a13 = null; GeofencingRequest a14 = null; ActivityRecognitionClient a15 = null; LocationServices a16 = null; Priority a17 = null; GeofencingEvent a18 = null; GeofenceStatusCodes a19 = null; addGeofences a20 = null; removeGeofences a21 = null; LocationSettingsRequest a22 = null; LocationSettingsResponse a23 = null; LocationSettingsStates a24 = null; CurrentLocationRequest a25 = null; LastLocationRequest a26 = null; getCurrentLocation a27 = null; getLastLocation a28 = null; requestLocationUpdates a29 = null; removeLocationUpdates a30 = null; flushLocations a31 = null; setMockMode a32 = null; setMockLocation a33 = null; LocationAvailability a34 = null; getLastKnownLocation a35 = null; requestSingleUpdate a36 = null; getBestProvider a37 = null; isProviderEnabled a38 = null; registerGnssStatusCallback a39 = null; unregisterGnssStatusCallback a40 = null; registerGnssMeasurementsCallback a41 = null; getGnssYearOfHardware a42 = null; getGnssHardwareModelName a43 = null; getGnssCapabilities a44 = null; GnssCapabilities a45 = null; GnssMeasurement a46 = null; GnssClock a47 = null; GnssNavigationMessage a48 = null; OnNmeaMessageListener a49 = null; addNmeaListener a50 = null; removeNmeaListener a51 = null; LocationProvider a52 = null; GpsStatus a53 = null; GpsSatellite a54 = null; getLatitude a55 = null; getLongitude a56 = null; getAltitude a57 = null; getSpeed a58 = null; getBearing a59 = null; getAccuracy a60 = null; distanceTo a61 = null; bearingTo a62 = null; getElapsedRealtimeNanos a63 = null; getVerticalAccuracyMeters a64 = null; getSpeedAccuracyMetersPerSecond a65 = null; getBearingAccuracyDegrees a66 = null; isMock a67 = null; GPS_PROVIDER a68 = null; NETWORK_PROVIDER a69 = null; PASSIVE_PROVIDER a70 = null; FUSED_PROVIDER a71 = null; PROVIDERS_CHANGED_ACTION a72 = null; MODE_CHANGED_ACTION a73 = null; EXTRA_LOCATION_ENABLED a74 = null; KEY_LOCATION_CHANGED a75 = null; KEY_PROVIDER_ENABLED a76 = null; KEY_PROXIMITY_ENTERING a77 = null; getFromLocation a78 = null; getFromLocationName a79 = null; GeocodeListener a80 = null; onLocationChanged a81 = null; onProviderEnabled a82 = null; onProviderDisabled a83 = null; onStatusChanged a84 = null; onFlushComplete a85 = null; onLocationResult a86 = null; onLocationAvailability a87 = null; PRIORITY_HIGH_ACCURACY a88 = null; PRIORITY_BALANCED_POWER_ACCURACY a89 = null; PRIORITY_LOW_POWER a90 = null; PRIORITY_PASSIVE a91 = null; setIntervalMillis a92 = null; setMinUpdateIntervalMillis a93 = null; setMaxUpdateDelayMillis a94 = null; location a95 = null; gps a96 = null; latitude a97 = null; longitude a98 = null; android a99 = null; androidx a100 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("location a0 = null; gps a1 = null; latitude a2 = null; longitude a3 = null; altitude a4 = null; speed a5 = null; bearing a6 = null; accuracy a7 = null; provider a8 = null; satellite a9 = null; geofence a10 = null; geocoder a11 = null; android a12 = null; androidx a13 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("location a0 = null; gps a1 = null; latitude a2 = null; longitude a3 = null; altitude a4 = null; speed a5 = null; bearing a6 = null; accuracy a7 = null; provider a8 = null; satellite a9 = null; geofence a10 = null; geocoder a11 = null; android a12 = null; androidx a13 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CLLocationManager", "nil", "CLLocation", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CLLocationManager *a0 = nil; CLLocation *a1 = nil; getCurrentLocation *a2 = nil; foundation *a3 = nil; location *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CLLocationManager *a0 = nil; CLLocation *a1 = nil; getCurrentLocation *a2 = nil; foundation *a3 = nil; location *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CLLocationManager", "nil", "CLLocation", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CLLocationManager *a0 = nil; CLLocation *a1 = nil; getCurrentLocation *a2 = nil; foundation *a3 = nil; location *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CLLocationManager *a0 = nil; CLLocation *a1 = nil; getCurrentLocation *a2 = nil; foundation *a3 = nil; location *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun locdeep438DartCsHtmlPythonConfirm() {
        // v0.1.438 locdeep audit: Dart DriftDatabase dyes as before and databaseBuilder stays plain, C# DbContext dyes as before; HTML data-loc dyes as before, Python databaseBuilder stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Geolocator", "var", "Position", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Geolocator = x; var a1: Position = x; var a2: getCurrentLocation = x; var a3: flutter = x; var a4: dart = x; var a5: location = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Geolocator = x; var a1: Position = x; var a2: getCurrentLocation = x; var a3: flutter = x; var a4: dart = x; var a5: location = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Geolocator", "var", "Position", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Geolocator = x; var a1: Position = x; var a2: getCurrentLocation = x; var a3: flutter = x; var a4: dart = x; var a5: location = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Geolocator = x; var a1: Position = x; var a2: getCurrentLocation = x; var a3: flutter = x; var a4: dart = x; var a5: location = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Geolocator", "null", "Geoposition", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Geolocator a0 = null; Geoposition a1 = null; getCurrentLocation a2 = null; windows a3 = null; system a4 = null; location a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Geolocator a0 = null; Geoposition a1 = null; getCurrentLocation a2 = null; windows a3 = null; system a4 = null; location a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Geolocator", "null", "Geoposition", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Geolocator a0 = null; Geoposition a1 = null; getCurrentLocation a2 = null; windows a3 = null; system a4 = null; location a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Geolocator a0 = null; Geoposition a1 = null; getCurrentLocation a2 = null; windows a3 = null; system a4 = null; location a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-loc", "room", "</div", "<script", "</script"),
            keywords("<div data-loc=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-loc=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-loc", "room", "</div", "<script", "</script"),
            keywords("<div data-loc=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-loc=\"secret\" room=\"x\"></div><script>const a = room;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = getCurrentLocation\nb = location\nc = gps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = getCurrentLocation\nb = location\nc = gps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = getCurrentLocation\nb = location\nc = gps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = getCurrentLocation\nb = location\nc = gps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: LocDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LocDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 438\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 438\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 438\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 438\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LocDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LocDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 438; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 438; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 438\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 438\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 438\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 438\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 438; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 438; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 438; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 438; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: LocDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LocDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 438\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 438\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 438\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 438\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LocDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LocDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 438; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 438; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 438\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 438\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 438\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 438\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 438; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 438; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 438; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 438; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("LocDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LocDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("LocDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LocDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
