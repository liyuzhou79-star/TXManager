package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageContactTest: contacts and calendar audit tests in
 * v0.1.327 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageContactTest {

    @Test
    fun contact327KotlinJavaJsSwift() {
        // v0.1.327 contact audit: Kotlin ContactsContract and CalendarContract, Java ContactsContract and Event, JS ContactsManager and ContactInfo, Swift CNContact and EKEvent dye; AppContact and Contacts stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ContactsContract", "val", "CalendarContract", "val", "Contacts", "val", "CommonDataKinds", "val", "Phone", "val", "Email", "val", "StructuredName", "val", "StructuredPostal", "val", "Organization", "val", "Im", "val", "Nickname", "val", "Note", "val", "Photo", "val", "Website", "val", "Identity", "val", "SipAddress", "val", "GroupMembership", "val", "RawContacts", "val", "RawContact", "val", "DataKinds", "val", "Groups", "val", "ContactGroup", "val", "QuickContact", "val", "AggregationExceptions", "val", "DeletedContacts", "val", "DisplayPhoto", "val", "StatusUpdates", "val", "Presence", "val", "StreamItems", "val", "StreamItemPhotos", "val", "ContactOptionsColumns", "val", "ContactColumns", "val", "Calendars", "val", "Events", "val", "Instances", "val", "Attendees", "val", "Reminders", "val", "ExtendedProperties", "val", "CalendarAlerts", "val", "CalendarCache", "val", "Event", "val", "Attendee", "val", "Reminder", "val", "Calendar", "val", "Contact", "val", "VCard", "val", "VCardProperty", "val", "Telephone", "val", "Address", "val", "Birthday", "val", "Anniversary", "val", "Title", "val", "Role", "val", "Categories", "val", "Geo", "val", "Kind", "val", "Gender", "val", "Related", "val", "VEvent", "val", "VTodo", "val", "VJournal", "val", "VFreeBusy", "val", "VTimeZone", "val", "VAlarm", "val", "Organizer", "val", "RecurrenceRule", "val", "EventAttendee", "val", "EventReminder", "val", "EventDateTime", "val", "CalendarList", "val", "CalendarListEntry", "val", "FreeBusyRequest", "val", "FreeBusyResponse", "val", "AclRule", "val", "ContactInfo", "val", "ContactField", "val", "ContactName", "val", "ContactOrganization", "val", "ContactAddress", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ContactsContract = x; val a1: CalendarContract = x; val a2: Contacts = x; val a3: CommonDataKinds = x; val a4: Phone = x; val a5: Email = x; val a6: StructuredName = x; val a7: StructuredPostal = x; val a8: Organization = x; val a9: Im = x; val a10: Nickname = x; val a11: Note = x; val a12: Photo = x; val a13: Website = x; val a14: Identity = x; val a15: SipAddress = x; val a16: GroupMembership = x; val a17: RawContacts = x; val a18: RawContact = x; val a19: DataKinds = x; val a20: Groups = x; val a21: ContactGroup = x; val a22: QuickContact = x; val a23: AggregationExceptions = x; val a24: DeletedContacts = x; val a25: DisplayPhoto = x; val a26: StatusUpdates = x; val a27: Presence = x; val a28: StreamItems = x; val a29: StreamItemPhotos = x; val a30: ContactOptionsColumns = x; val a31: ContactColumns = x; val a32: Calendars = x; val a33: Events = x; val a34: Instances = x; val a35: Attendees = x; val a36: Reminders = x; val a37: ExtendedProperties = x; val a38: CalendarAlerts = x; val a39: CalendarCache = x; val a40: Event = x; val a41: Attendee = x; val a42: Reminder = x; val a43: Calendar = x; val a44: Contact = x; val a45: VCard = x; val a46: VCardProperty = x; val a47: Telephone = x; val a48: Address = x; val a49: Birthday = x; val a50: Anniversary = x; val a51: Title = x; val a52: Role = x; val a53: Categories = x; val a54: Geo = x; val a55: Kind = x; val a56: Gender = x; val a57: Related = x; val a58: VEvent = x; val a59: VTodo = x; val a60: VJournal = x; val a61: VFreeBusy = x; val a62: VTimeZone = x; val a63: VAlarm = x; val a64: Organizer = x; val a65: RecurrenceRule = x; val a66: EventAttendee = x; val a67: EventReminder = x; val a68: EventDateTime = x; val a69: CalendarList = x; val a70: CalendarListEntry = x; val a71: FreeBusyRequest = x; val a72: FreeBusyResponse = x; val a73: AclRule = x; val a74: ContactInfo = x; val a75: ContactField = x; val a76: ContactName = x; val a77: ContactOrganization = x; val a78: ContactAddress = x; val a79: AppContact = x; val a80: android = x; val a81: provider = x; val a82: contacts = x; val a83: calendar = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ContactsContract = x; val a1: CalendarContract = x; val a2: Contacts = x; val a3: CommonDataKinds = x; val a4: Phone = x; val a5: Email = x; val a6: StructuredName = x; val a7: StructuredPostal = x; val a8: Organization = x; val a9: Im = x; val a10: Nickname = x; val a11: Note = x; val a12: Photo = x; val a13: Website = x; val a14: Identity = x; val a15: SipAddress = x; val a16: GroupMembership = x; val a17: RawContacts = x; val a18: RawContact = x; val a19: DataKinds = x; val a20: Groups = x; val a21: ContactGroup = x; val a22: QuickContact = x; val a23: AggregationExceptions = x; val a24: DeletedContacts = x; val a25: DisplayPhoto = x; val a26: StatusUpdates = x; val a27: Presence = x; val a28: StreamItems = x; val a29: StreamItemPhotos = x; val a30: ContactOptionsColumns = x; val a31: ContactColumns = x; val a32: Calendars = x; val a33: Events = x; val a34: Instances = x; val a35: Attendees = x; val a36: Reminders = x; val a37: ExtendedProperties = x; val a38: CalendarAlerts = x; val a39: CalendarCache = x; val a40: Event = x; val a41: Attendee = x; val a42: Reminder = x; val a43: Calendar = x; val a44: Contact = x; val a45: VCard = x; val a46: VCardProperty = x; val a47: Telephone = x; val a48: Address = x; val a49: Birthday = x; val a50: Anniversary = x; val a51: Title = x; val a52: Role = x; val a53: Categories = x; val a54: Geo = x; val a55: Kind = x; val a56: Gender = x; val a57: Related = x; val a58: VEvent = x; val a59: VTodo = x; val a60: VJournal = x; val a61: VFreeBusy = x; val a62: VTimeZone = x; val a63: VAlarm = x; val a64: Organizer = x; val a65: RecurrenceRule = x; val a66: EventAttendee = x; val a67: EventReminder = x; val a68: EventDateTime = x; val a69: CalendarList = x; val a70: CalendarListEntry = x; val a71: FreeBusyRequest = x; val a72: FreeBusyResponse = x; val a73: AclRule = x; val a74: ContactInfo = x; val a75: ContactField = x; val a76: ContactName = x; val a77: ContactOrganization = x; val a78: ContactAddress = x; val a79: AppContact = x; val a80: android = x; val a81: provider = x; val a82: contacts = x; val a83: calendar = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "ContactsContract", "val", "CalendarContract", "val", "val", "Event", "val", "true"),
            keywords("val a: ContactsContract = f; val b: CalendarContract = s; val c: AppContact = v; val d: Event = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: ContactsContract = f; val b: CalendarContract = s; val c: AppContact = v; val d: Event = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ContactsContract", "null", "CalendarContract", "null", "Contacts", "null", "CommonDataKinds", "null", "Phone", "null", "Email", "null", "StructuredName", "null", "StructuredPostal", "null", "Organization", "null", "Im", "null", "Nickname", "null", "Note", "null", "Photo", "null", "Website", "null", "Identity", "null", "SipAddress", "null", "GroupMembership", "null", "RawContacts", "null", "RawContact", "null", "DataKinds", "null", "Groups", "null", "ContactGroup", "null", "QuickContact", "null", "AggregationExceptions", "null", "DeletedContacts", "null", "DisplayPhoto", "null", "StatusUpdates", "null", "Presence", "null", "StreamItems", "null", "StreamItemPhotos", "null", "ContactOptionsColumns", "null", "ContactColumns", "null", "Calendars", "null", "Events", "null", "Instances", "null", "Attendees", "null", "Reminders", "null", "ExtendedProperties", "null", "CalendarAlerts", "null", "CalendarCache", "null", "Event", "null", "Attendee", "null", "Reminder", "null", "Calendar", "null", "Contact", "null", "VCard", "null", "VCardProperty", "null", "Telephone", "null", "Address", "null", "Birthday", "null", "Anniversary", "null", "Title", "null", "Role", "null", "Categories", "null", "Geo", "null", "Kind", "null", "Gender", "null", "Related", "null", "VEvent", "null", "VTodo", "null", "VJournal", "null", "VFreeBusy", "null", "VTimeZone", "null", "VAlarm", "null", "Organizer", "null", "RecurrenceRule", "null", "EventAttendee", "null", "EventReminder", "null", "EventDateTime", "null", "CalendarList", "null", "CalendarListEntry", "null", "FreeBusyRequest", "null", "FreeBusyResponse", "null", "AclRule", "null", "ContactInfo", "null", "ContactField", "null", "ContactName", "null", "ContactOrganization", "null", "ContactAddress", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ContactsContract a0 = null; CalendarContract a1 = null; Contacts a2 = null; CommonDataKinds a3 = null; Phone a4 = null; Email a5 = null; StructuredName a6 = null; StructuredPostal a7 = null; Organization a8 = null; Im a9 = null; Nickname a10 = null; Note a11 = null; Photo a12 = null; Website a13 = null; Identity a14 = null; SipAddress a15 = null; GroupMembership a16 = null; RawContacts a17 = null; RawContact a18 = null; DataKinds a19 = null; Groups a20 = null; ContactGroup a21 = null; QuickContact a22 = null; AggregationExceptions a23 = null; DeletedContacts a24 = null; DisplayPhoto a25 = null; StatusUpdates a26 = null; Presence a27 = null; StreamItems a28 = null; StreamItemPhotos a29 = null; ContactOptionsColumns a30 = null; ContactColumns a31 = null; Calendars a32 = null; Events a33 = null; Instances a34 = null; Attendees a35 = null; Reminders a36 = null; ExtendedProperties a37 = null; CalendarAlerts a38 = null; CalendarCache a39 = null; Event a40 = null; Attendee a41 = null; Reminder a42 = null; Calendar a43 = null; Contact a44 = null; VCard a45 = null; VCardProperty a46 = null; Telephone a47 = null; Address a48 = null; Birthday a49 = null; Anniversary a50 = null; Title a51 = null; Role a52 = null; Categories a53 = null; Geo a54 = null; Kind a55 = null; Gender a56 = null; Related a57 = null; VEvent a58 = null; VTodo a59 = null; VJournal a60 = null; VFreeBusy a61 = null; VTimeZone a62 = null; VAlarm a63 = null; Organizer a64 = null; RecurrenceRule a65 = null; EventAttendee a66 = null; EventReminder a67 = null; EventDateTime a68 = null; CalendarList a69 = null; CalendarListEntry a70 = null; FreeBusyRequest a71 = null; FreeBusyResponse a72 = null; AclRule a73 = null; ContactInfo a74 = null; ContactField a75 = null; ContactName a76 = null; ContactOrganization a77 = null; ContactAddress a78 = null; AppContact a79 = null; android a80 = null; provider a81 = null; contacts a82 = null; calendar a83 = null; event a84 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ContactsContract a0 = null; CalendarContract a1 = null; Contacts a2 = null; CommonDataKinds a3 = null; Phone a4 = null; Email a5 = null; StructuredName a6 = null; StructuredPostal a7 = null; Organization a8 = null; Im a9 = null; Nickname a10 = null; Note a11 = null; Photo a12 = null; Website a13 = null; Identity a14 = null; SipAddress a15 = null; GroupMembership a16 = null; RawContacts a17 = null; RawContact a18 = null; DataKinds a19 = null; Groups a20 = null; ContactGroup a21 = null; QuickContact a22 = null; AggregationExceptions a23 = null; DeletedContacts a24 = null; DisplayPhoto a25 = null; StatusUpdates a26 = null; Presence a27 = null; StreamItems a28 = null; StreamItemPhotos a29 = null; ContactOptionsColumns a30 = null; ContactColumns a31 = null; Calendars a32 = null; Events a33 = null; Instances a34 = null; Attendees a35 = null; Reminders a36 = null; ExtendedProperties a37 = null; CalendarAlerts a38 = null; CalendarCache a39 = null; Event a40 = null; Attendee a41 = null; Reminder a42 = null; Calendar a43 = null; Contact a44 = null; VCard a45 = null; VCardProperty a46 = null; Telephone a47 = null; Address a48 = null; Birthday a49 = null; Anniversary a50 = null; Title a51 = null; Role a52 = null; Categories a53 = null; Geo a54 = null; Kind a55 = null; Gender a56 = null; Related a57 = null; VEvent a58 = null; VTodo a59 = null; VJournal a60 = null; VFreeBusy a61 = null; VTimeZone a62 = null; VAlarm a63 = null; Organizer a64 = null; RecurrenceRule a65 = null; EventAttendee a66 = null; EventReminder a67 = null; EventDateTime a68 = null; CalendarList a69 = null; CalendarListEntry a70 = null; FreeBusyRequest a71 = null; FreeBusyResponse a72 = null; AclRule a73 = null; ContactInfo a74 = null; ContactField a75 = null; ContactName a76 = null; ContactOrganization a77 = null; ContactAddress a78 = null; AppContact a79 = null; android a80 = null; provider a81 = null; contacts a82 = null; calendar a83 = null; event a84 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("ContactsContract", "null", "CalendarContract", "null", "boolean", "true"),
            keywords("ContactsContract a = null; CalendarContract b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ContactsContract a = null; CalendarContract b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "ContactsManager", "const", "ContactInfo", "const", "ContactAddress", "const", "ContactProperty", "const", "Contact", "const", "ContactField", "const", "ContactName", "const", "ContactOrganization", "const", "PhoneNumber", "const", "EmailAddress", "const", "PostalAddress", "const", "InstantMessageAddress", "const", "Calendar", "const", "EventApi", "const", "EventInput", "const", "EventSourceInput", "const", "CalendarOptions", "const", "DateSelectArg", "const", "EventClickArg", "const", "EventDropArg", "const", "ViewApi", "const", "DayCellContentArg", "const", "Event", "const", "Attendee", "const", "Reminder", "const", "RRule", "const", "RRuleSet", "const", "Frequency", "const", "Weekday", "const", "VCard", "const", "ICalendar", "const", "CalendarEvent", "const", "EventAttendee", "const", "EventReminder", "const", "const", "const", "const", "navigator", "const", "document", "const", "true"),
            keywords("const a0 = ContactsManager; const a1 = ContactInfo; const a2 = ContactAddress; const a3 = ContactProperty; const a4 = Contact; const a5 = ContactField; const a6 = ContactName; const a7 = ContactOrganization; const a8 = PhoneNumber; const a9 = EmailAddress; const a10 = PostalAddress; const a11 = InstantMessageAddress; const a12 = Calendar; const a13 = EventApi; const a14 = EventInput; const a15 = EventSourceInput; const a16 = CalendarOptions; const a17 = DateSelectArg; const a18 = EventClickArg; const a19 = EventDropArg; const a20 = ViewApi; const a21 = DayCellContentArg; const a22 = Event; const a23 = Attendee; const a24 = Reminder; const a25 = RRule; const a26 = RRuleSet; const a27 = Frequency; const a28 = Weekday; const a29 = VCard; const a30 = ICalendar; const a31 = CalendarEvent; const a32 = EventAttendee; const a33 = EventReminder; const a34 = AppContact; const a35 = contacts; const a36 = calendar; const a37 = navigator; const a38 = document; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ContactsManager; const a1 = ContactInfo; const a2 = ContactAddress; const a3 = ContactProperty; const a4 = Contact; const a5 = ContactField; const a6 = ContactName; const a7 = ContactOrganization; const a8 = PhoneNumber; const a9 = EmailAddress; const a10 = PostalAddress; const a11 = InstantMessageAddress; const a12 = Calendar; const a13 = EventApi; const a14 = EventInput; const a15 = EventSourceInput; const a16 = CalendarOptions; const a17 = DateSelectArg; const a18 = EventClickArg; const a19 = EventDropArg; const a20 = ViewApi; const a21 = DayCellContentArg; const a22 = Event; const a23 = Attendee; const a24 = Reminder; const a25 = RRule; const a26 = RRuleSet; const a27 = Frequency; const a28 = Weekday; const a29 = VCard; const a30 = ICalendar; const a31 = CalendarEvent; const a32 = EventAttendee; const a33 = EventReminder; const a34 = AppContact; const a35 = contacts; const a36 = calendar; const a37 = navigator; const a38 = document; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "ContactsManager", "const", "ContactInfo", "const", "Calendar", "const", "true"),
            keywords("const a = ContactsManager; const n = ContactInfo; const e = Calendar; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = ContactsManager; const n = ContactInfo; const e = Calendar; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "ContactsManager", "let", "ContactInfo", "let", "ContactAddress", "let", "ContactProperty", "let", "Contact", "let", "ContactField", "let", "ContactName", "let", "ContactOrganization", "let", "PhoneNumber", "let", "EmailAddress", "let", "PostalAddress", "let", "InstantMessageAddress", "let", "Calendar", "let", "EventApi", "let", "EventInput", "let", "EventSourceInput", "let", "CalendarOptions", "let", "DateSelectArg", "let", "EventClickArg", "let", "EventDropArg", "let", "ViewApi", "let", "DayCellContentArg", "let", "Event", "let", "Attendee", "let", "Reminder", "let", "RRule", "let", "RRuleSet", "let", "Frequency", "let", "Weekday", "let", "VCard", "let", "ICalendar", "let", "CalendarEvent", "let", "EventAttendee", "let", "EventReminder", "let", "let", "let", "let", "navigator", "let", "document", "const", "boolean", "true"),
            keywords("let a0: ContactsManager = x; let a1: ContactInfo = x; let a2: ContactAddress = x; let a3: ContactProperty = x; let a4: Contact = x; let a5: ContactField = x; let a6: ContactName = x; let a7: ContactOrganization = x; let a8: PhoneNumber = x; let a9: EmailAddress = x; let a10: PostalAddress = x; let a11: InstantMessageAddress = x; let a12: Calendar = x; let a13: EventApi = x; let a14: EventInput = x; let a15: EventSourceInput = x; let a16: CalendarOptions = x; let a17: DateSelectArg = x; let a18: EventClickArg = x; let a19: EventDropArg = x; let a20: ViewApi = x; let a21: DayCellContentArg = x; let a22: Event = x; let a23: Attendee = x; let a24: Reminder = x; let a25: RRule = x; let a26: RRuleSet = x; let a27: Frequency = x; let a28: Weekday = x; let a29: VCard = x; let a30: ICalendar = x; let a31: CalendarEvent = x; let a32: EventAttendee = x; let a33: EventReminder = x; let a34: AppContact = x; let a35: contacts = x; let a36: calendar = x; let a37: navigator = x; let a38: document = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ContactsManager = x; let a1: ContactInfo = x; let a2: ContactAddress = x; let a3: ContactProperty = x; let a4: Contact = x; let a5: ContactField = x; let a6: ContactName = x; let a7: ContactOrganization = x; let a8: PhoneNumber = x; let a9: EmailAddress = x; let a10: PostalAddress = x; let a11: InstantMessageAddress = x; let a12: Calendar = x; let a13: EventApi = x; let a14: EventInput = x; let a15: EventSourceInput = x; let a16: CalendarOptions = x; let a17: DateSelectArg = x; let a18: EventClickArg = x; let a19: EventDropArg = x; let a20: ViewApi = x; let a21: DayCellContentArg = x; let a22: Event = x; let a23: Attendee = x; let a24: Reminder = x; let a25: RRule = x; let a26: RRuleSet = x; let a27: Frequency = x; let a28: Weekday = x; let a29: VCard = x; let a30: ICalendar = x; let a31: CalendarEvent = x; let a32: EventAttendee = x; let a33: EventReminder = x; let a34: AppContact = x; let a35: contacts = x; let a36: calendar = x; let a37: navigator = x; let a38: document = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "ContactsManager", "const", "true"),
            keywords("let a: ContactsManager = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ContactsManager = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CNContact", "var", "CNMutableContact", "var", "CNContactStore", "var", "CNContactFetchRequest", "var", "CNContactFormatter", "var", "CNContactProperty", "var", "CNLabeledValue", "var", "CNPhoneNumber", "var", "CNPostalAddress", "var", "CNMutablePostalAddress", "var", "CNPostalAddressFormatter", "var", "CNContactRelation", "var", "CNSocialProfile", "var", "CNInstantMessageAddress", "var", "CNGroup", "var", "CNMutableGroup", "var", "CNContainer", "var", "CNSaveRequest", "var", "CNContactVCardSerialization", "var", "CNContactViewController", "var", "CNContactPickerViewController", "var", "CNContactPickerDelegate", "var", "CNContactViewControllerDelegate", "var", "CNAuthorizationStatus", "var", "CNEntityType", "var", "CNContactType", "var", "EKEvent", "var", "EKEventStore", "var", "EKCalendar", "var", "EKCalendarItem", "var", "EKReminder", "var", "EKAlarm", "var", "EKParticipant", "var", "EKAttendee", "var", "EKOrganizer", "var", "EKRecurrenceRule", "var", "EKRecurrenceEnd", "var", "EKRecurrenceDayOfWeek", "var", "EKStructuredLocation", "var", "EKSource", "var", "EKCalendarChooser", "var", "EKEventViewController", "var", "EKEventEditViewController", "var", "EKEventEditViewDelegate", "var", "EKEventViewDelegate", "var", "EKCalendarChooserDelegate", "var", "EKEventAvailability", "var", "EKEventStatus", "var", "EKParticipantRole", "var", "EKParticipantStatus", "var", "EKParticipantType", "var", "EKSpan", "var", "EKEntityType", "var", "EKAuthorizationStatus", "var", "EKSourceType", "var", "EKCalendarType", "var", "EKReminderPriority", "var", "ABAddressBook", "var", "ABRecord", "var", "ABPerson", "var", "ABGroup", "var", "ABMultiValue", "var", "Calendar", "var", "Event", "var", "Attendee", "var", "Reminder", "var", "Contact", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CNContact = x; var a1: CNMutableContact = x; var a2: CNContactStore = x; var a3: CNContactFetchRequest = x; var a4: CNContactFormatter = x; var a5: CNContactProperty = x; var a6: CNLabeledValue = x; var a7: CNPhoneNumber = x; var a8: CNPostalAddress = x; var a9: CNMutablePostalAddress = x; var a10: CNPostalAddressFormatter = x; var a11: CNContactRelation = x; var a12: CNSocialProfile = x; var a13: CNInstantMessageAddress = x; var a14: CNGroup = x; var a15: CNMutableGroup = x; var a16: CNContainer = x; var a17: CNSaveRequest = x; var a18: CNContactVCardSerialization = x; var a19: CNContactViewController = x; var a20: CNContactPickerViewController = x; var a21: CNContactPickerDelegate = x; var a22: CNContactViewControllerDelegate = x; var a23: CNAuthorizationStatus = x; var a24: CNEntityType = x; var a25: CNContactType = x; var a26: EKEvent = x; var a27: EKEventStore = x; var a28: EKCalendar = x; var a29: EKCalendarItem = x; var a30: EKReminder = x; var a31: EKAlarm = x; var a32: EKParticipant = x; var a33: EKAttendee = x; var a34: EKOrganizer = x; var a35: EKRecurrenceRule = x; var a36: EKRecurrenceEnd = x; var a37: EKRecurrenceDayOfWeek = x; var a38: EKStructuredLocation = x; var a39: EKSource = x; var a40: EKCalendarChooser = x; var a41: EKEventViewController = x; var a42: EKEventEditViewController = x; var a43: EKEventEditViewDelegate = x; var a44: EKEventViewDelegate = x; var a45: EKCalendarChooserDelegate = x; var a46: EKEventAvailability = x; var a47: EKEventStatus = x; var a48: EKParticipantRole = x; var a49: EKParticipantStatus = x; var a50: EKParticipantType = x; var a51: EKSpan = x; var a52: EKEntityType = x; var a53: EKAuthorizationStatus = x; var a54: EKSourceType = x; var a55: EKCalendarType = x; var a56: EKReminderPriority = x; var a57: ABAddressBook = x; var a58: ABRecord = x; var a59: ABPerson = x; var a60: ABGroup = x; var a61: ABMultiValue = x; var a62: Calendar = x; var a63: Event = x; var a64: Attendee = x; var a65: Reminder = x; var a66: Contact = x; var a67: AppContact = x; var a68: Contacts = x; var a69: EventKit = x; var a70: ContactsUI = x; var a71: EventKitUI = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CNContact = x; var a1: CNMutableContact = x; var a2: CNContactStore = x; var a3: CNContactFetchRequest = x; var a4: CNContactFormatter = x; var a5: CNContactProperty = x; var a6: CNLabeledValue = x; var a7: CNPhoneNumber = x; var a8: CNPostalAddress = x; var a9: CNMutablePostalAddress = x; var a10: CNPostalAddressFormatter = x; var a11: CNContactRelation = x; var a12: CNSocialProfile = x; var a13: CNInstantMessageAddress = x; var a14: CNGroup = x; var a15: CNMutableGroup = x; var a16: CNContainer = x; var a17: CNSaveRequest = x; var a18: CNContactVCardSerialization = x; var a19: CNContactViewController = x; var a20: CNContactPickerViewController = x; var a21: CNContactPickerDelegate = x; var a22: CNContactViewControllerDelegate = x; var a23: CNAuthorizationStatus = x; var a24: CNEntityType = x; var a25: CNContactType = x; var a26: EKEvent = x; var a27: EKEventStore = x; var a28: EKCalendar = x; var a29: EKCalendarItem = x; var a30: EKReminder = x; var a31: EKAlarm = x; var a32: EKParticipant = x; var a33: EKAttendee = x; var a34: EKOrganizer = x; var a35: EKRecurrenceRule = x; var a36: EKRecurrenceEnd = x; var a37: EKRecurrenceDayOfWeek = x; var a38: EKStructuredLocation = x; var a39: EKSource = x; var a40: EKCalendarChooser = x; var a41: EKEventViewController = x; var a42: EKEventEditViewController = x; var a43: EKEventEditViewDelegate = x; var a44: EKEventViewDelegate = x; var a45: EKCalendarChooserDelegate = x; var a46: EKEventAvailability = x; var a47: EKEventStatus = x; var a48: EKParticipantRole = x; var a49: EKParticipantStatus = x; var a50: EKParticipantType = x; var a51: EKSpan = x; var a52: EKEntityType = x; var a53: EKAuthorizationStatus = x; var a54: EKSourceType = x; var a55: EKCalendarType = x; var a56: EKReminderPriority = x; var a57: ABAddressBook = x; var a58: ABRecord = x; var a59: ABPerson = x; var a60: ABGroup = x; var a61: ABMultiValue = x; var a62: Calendar = x; var a63: Event = x; var a64: Attendee = x; var a65: Reminder = x; var a66: Contact = x; var a67: AppContact = x; var a68: Contacts = x; var a69: EventKit = x; var a70: ContactsUI = x; var a71: EventKitUI = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CNContact", "var", "EKEvent", "var", "var", "EKEventStore", "let", "true"),
            keywords("var a: CNContact = c; var b: EKEvent = m; var c: Contacts = k; var d: EKEventStore = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: CNContact = c; var b: EKEvent = m; var c: Contacts = k; var d: EKEventStore = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun contact327DartScalaCsGroovy() {
        // v0.1.327 contact audit: Dart Contact and DeviceCalendarPlugin, Scala ContactsContract and CalendarContract, C# Contact and Appointment, Groovy ContactsContract and CalendarContract dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Contact", "var", "FlutterContacts", "var", "Phone", "var", "Email", "var", "Address", "var", "Organization", "var", "Website", "var", "SocialMedia", "var", "Event", "var", "Note", "var", "Name", "var", "Account", "var", "Group", "var", "FastContacts", "var", "StructuredName", "var", "Item", "var", "PostalAddress", "var", "DeviceCalendarPlugin", "var", "Calendar", "var", "Attendee", "var", "Reminder", "var", "RecurrenceRule", "var", "RecurrenceFrequency", "var", "DaysOfWeek", "var", "WeekOfMonth", "var", "EventStatus", "var", "AttendeeStatus", "var", "AttendeeRole", "var", "AttendeeType", "var", "Add2Calendar", "var", "IOSParams", "var", "AndroidParams", "var", "Recurrence", "var", "Frequency", "var", "TableCalendar", "var", "CalendarBuilders", "var", "CalendarStyle", "var", "HeaderStyle", "var", "DaysOfWeekStyle", "var", "CalendarFormat", "var", "StartingDayOfWeek", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Contact = x; var a1: FlutterContacts = x; var a2: Phone = x; var a3: Email = x; var a4: Address = x; var a5: Organization = x; var a6: Website = x; var a7: SocialMedia = x; var a8: Event = x; var a9: Note = x; var a10: Name = x; var a11: Account = x; var a12: Group = x; var a13: FastContacts = x; var a14: StructuredName = x; var a15: Item = x; var a16: PostalAddress = x; var a17: DeviceCalendarPlugin = x; var a18: Calendar = x; var a19: Attendee = x; var a20: Reminder = x; var a21: RecurrenceRule = x; var a22: RecurrenceFrequency = x; var a23: DaysOfWeek = x; var a24: WeekOfMonth = x; var a25: EventStatus = x; var a26: AttendeeStatus = x; var a27: AttendeeRole = x; var a28: AttendeeType = x; var a29: Add2Calendar = x; var a30: IOSParams = x; var a31: AndroidParams = x; var a32: Recurrence = x; var a33: Frequency = x; var a34: TableCalendar = x; var a35: CalendarBuilders = x; var a36: CalendarStyle = x; var a37: HeaderStyle = x; var a38: DaysOfWeekStyle = x; var a39: CalendarFormat = x; var a40: StartingDayOfWeek = x; var a41: AppContact = x; var a42: flutter_contacts = x; var a43: device_calendar = x; var a44: add_2_calendar = x; var a45: table_calendar = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Contact = x; var a1: FlutterContacts = x; var a2: Phone = x; var a3: Email = x; var a4: Address = x; var a5: Organization = x; var a6: Website = x; var a7: SocialMedia = x; var a8: Event = x; var a9: Note = x; var a10: Name = x; var a11: Account = x; var a12: Group = x; var a13: FastContacts = x; var a14: StructuredName = x; var a15: Item = x; var a16: PostalAddress = x; var a17: DeviceCalendarPlugin = x; var a18: Calendar = x; var a19: Attendee = x; var a20: Reminder = x; var a21: RecurrenceRule = x; var a22: RecurrenceFrequency = x; var a23: DaysOfWeek = x; var a24: WeekOfMonth = x; var a25: EventStatus = x; var a26: AttendeeStatus = x; var a27: AttendeeRole = x; var a28: AttendeeType = x; var a29: Add2Calendar = x; var a30: IOSParams = x; var a31: AndroidParams = x; var a32: Recurrence = x; var a33: Frequency = x; var a34: TableCalendar = x; var a35: CalendarBuilders = x; var a36: CalendarStyle = x; var a37: HeaderStyle = x; var a38: DaysOfWeekStyle = x; var a39: CalendarFormat = x; var a40: StartingDayOfWeek = x; var a41: AppContact = x; var a42: flutter_contacts = x; var a43: device_calendar = x; var a44: add_2_calendar = x; var a45: table_calendar = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Contact", "var", "DeviceCalendarPlugin", "var", "var", "true"),
            keywords("var a: Contact = f; var b: DeviceCalendarPlugin = c; var c: AppContact = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: Contact = f; var b: DeviceCalendarPlugin = c; var c: AppContact = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "ContactsContract", "null", "val", "CalendarContract", "null", "val", "Contacts", "null", "val", "CommonDataKinds", "null", "val", "Phone", "null", "val", "Email", "null", "val", "StructuredName", "null", "val", "StructuredPostal", "null", "val", "Organization", "null", "val", "Im", "null", "val", "Nickname", "null", "val", "Note", "null", "val", "Photo", "null", "val", "Website", "null", "val", "Identity", "null", "val", "SipAddress", "null", "val", "GroupMembership", "null", "val", "RawContacts", "null", "val", "RawContact", "null", "val", "DataKinds", "null", "val", "Groups", "null", "val", "ContactGroup", "null", "val", "QuickContact", "null", "val", "AggregationExceptions", "null", "val", "DeletedContacts", "null", "val", "DisplayPhoto", "null", "val", "StatusUpdates", "null", "val", "Presence", "null", "val", "StreamItems", "null", "val", "StreamItemPhotos", "null", "val", "ContactOptionsColumns", "null", "val", "ContactColumns", "null", "val", "Calendars", "null", "val", "Events", "null", "val", "Instances", "null", "val", "Attendees", "null", "val", "Reminders", "null", "val", "ExtendedProperties", "null", "val", "CalendarAlerts", "null", "val", "CalendarCache", "null", "val", "Event", "null", "val", "Attendee", "null", "val", "Reminder", "null", "val", "Calendar", "null", "val", "Contact", "null", "val", "VCard", "null", "val", "VCardProperty", "null", "val", "Telephone", "null", "val", "Address", "null", "val", "Birthday", "null", "val", "Anniversary", "null", "val", "Title", "null", "val", "Role", "null", "val", "Categories", "null", "val", "Geo", "null", "val", "Kind", "null", "val", "Gender", "null", "val", "Related", "null", "val", "VEvent", "null", "val", "VTodo", "null", "val", "VJournal", "null", "val", "VFreeBusy", "null", "val", "VTimeZone", "null", "val", "VAlarm", "null", "val", "Organizer", "null", "val", "RecurrenceRule", "null", "val", "EventAttendee", "null", "val", "EventReminder", "null", "val", "EventDateTime", "null", "val", "CalendarList", "null", "val", "CalendarListEntry", "null", "val", "FreeBusyRequest", "null", "val", "FreeBusyResponse", "null", "val", "AclRule", "null", "val", "ContactInfo", "null", "val", "ContactField", "null", "val", "ContactName", "null", "val", "ContactOrganization", "null", "val", "ContactAddress", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ContactsContract = null; val a1: CalendarContract = null; val a2: Contacts = null; val a3: CommonDataKinds = null; val a4: Phone = null; val a5: Email = null; val a6: StructuredName = null; val a7: StructuredPostal = null; val a8: Organization = null; val a9: Im = null; val a10: Nickname = null; val a11: Note = null; val a12: Photo = null; val a13: Website = null; val a14: Identity = null; val a15: SipAddress = null; val a16: GroupMembership = null; val a17: RawContacts = null; val a18: RawContact = null; val a19: DataKinds = null; val a20: Groups = null; val a21: ContactGroup = null; val a22: QuickContact = null; val a23: AggregationExceptions = null; val a24: DeletedContacts = null; val a25: DisplayPhoto = null; val a26: StatusUpdates = null; val a27: Presence = null; val a28: StreamItems = null; val a29: StreamItemPhotos = null; val a30: ContactOptionsColumns = null; val a31: ContactColumns = null; val a32: Calendars = null; val a33: Events = null; val a34: Instances = null; val a35: Attendees = null; val a36: Reminders = null; val a37: ExtendedProperties = null; val a38: CalendarAlerts = null; val a39: CalendarCache = null; val a40: Event = null; val a41: Attendee = null; val a42: Reminder = null; val a43: Calendar = null; val a44: Contact = null; val a45: VCard = null; val a46: VCardProperty = null; val a47: Telephone = null; val a48: Address = null; val a49: Birthday = null; val a50: Anniversary = null; val a51: Title = null; val a52: Role = null; val a53: Categories = null; val a54: Geo = null; val a55: Kind = null; val a56: Gender = null; val a57: Related = null; val a58: VEvent = null; val a59: VTodo = null; val a60: VJournal = null; val a61: VFreeBusy = null; val a62: VTimeZone = null; val a63: VAlarm = null; val a64: Organizer = null; val a65: RecurrenceRule = null; val a66: EventAttendee = null; val a67: EventReminder = null; val a68: EventDateTime = null; val a69: CalendarList = null; val a70: CalendarListEntry = null; val a71: FreeBusyRequest = null; val a72: FreeBusyResponse = null; val a73: AclRule = null; val a74: ContactInfo = null; val a75: ContactField = null; val a76: ContactName = null; val a77: ContactOrganization = null; val a78: ContactAddress = null; val a79: AppContact = null; val a80: android = null; val a81: provider = null; val a82: contacts = null; val a83: calendar = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ContactsContract = null; val a1: CalendarContract = null; val a2: Contacts = null; val a3: CommonDataKinds = null; val a4: Phone = null; val a5: Email = null; val a6: StructuredName = null; val a7: StructuredPostal = null; val a8: Organization = null; val a9: Im = null; val a10: Nickname = null; val a11: Note = null; val a12: Photo = null; val a13: Website = null; val a14: Identity = null; val a15: SipAddress = null; val a16: GroupMembership = null; val a17: RawContacts = null; val a18: RawContact = null; val a19: DataKinds = null; val a20: Groups = null; val a21: ContactGroup = null; val a22: QuickContact = null; val a23: AggregationExceptions = null; val a24: DeletedContacts = null; val a25: DisplayPhoto = null; val a26: StatusUpdates = null; val a27: Presence = null; val a28: StreamItems = null; val a29: StreamItemPhotos = null; val a30: ContactOptionsColumns = null; val a31: ContactColumns = null; val a32: Calendars = null; val a33: Events = null; val a34: Instances = null; val a35: Attendees = null; val a36: Reminders = null; val a37: ExtendedProperties = null; val a38: CalendarAlerts = null; val a39: CalendarCache = null; val a40: Event = null; val a41: Attendee = null; val a42: Reminder = null; val a43: Calendar = null; val a44: Contact = null; val a45: VCard = null; val a46: VCardProperty = null; val a47: Telephone = null; val a48: Address = null; val a49: Birthday = null; val a50: Anniversary = null; val a51: Title = null; val a52: Role = null; val a53: Categories = null; val a54: Geo = null; val a55: Kind = null; val a56: Gender = null; val a57: Related = null; val a58: VEvent = null; val a59: VTodo = null; val a60: VJournal = null; val a61: VFreeBusy = null; val a62: VTimeZone = null; val a63: VAlarm = null; val a64: Organizer = null; val a65: RecurrenceRule = null; val a66: EventAttendee = null; val a67: EventReminder = null; val a68: EventDateTime = null; val a69: CalendarList = null; val a70: CalendarListEntry = null; val a71: FreeBusyRequest = null; val a72: FreeBusyResponse = null; val a73: AclRule = null; val a74: ContactInfo = null; val a75: ContactField = null; val a76: ContactName = null; val a77: ContactOrganization = null; val a78: ContactAddress = null; val a79: AppContact = null; val a80: android = null; val a81: provider = null; val a82: contacts = null; val a83: calendar = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "ContactsContract", "null", "val", "CalendarContract", "null", "val", "true"),
            keywords("val a: ContactsContract = null; val b: CalendarContract = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: ContactsContract = null; val b: CalendarContract = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("Contact", "null", "ContactStore", "null", "ContactManager", "null", "ContactInformation", "null", "ContactPhone", "null", "ContactEmail", "null", "ContactAddress", "null", "ContactJobInfo", "null", "ContactSignificantOther", "null", "ContactWebsite", "null", "ContactDate", "null", "ContactInstantMessage", "null", "ContactAnnotation", "null", "ContactAnnotationStore", "null", "ContactList", "null", "ContactPanel", "null", "ContactFieldType", "null", "ContactFieldCategory", "null", "ContactPhoneKind", "null", "ContactEmailKind", "null", "ContactAddressKind", "null", "ContactWebsiteKind", "null", "ContactDateKind", "null", "Appointment", "null", "AppointmentStore", "null", "AppointmentManager", "null", "AppointmentCalendar", "null", "AppointmentInvitee", "null", "AppointmentRecurrence", "null", "AppointmentProperties", "null", "AppointmentDetailsKind", "null", "AppointmentBusyStatus", "null", "AppointmentSensitivity", "null", "AppointmentParticipantRole", "null", "AppointmentParticipantResponse", "null", "AppointmentDayOfWeek", "null", "AppointmentRecurrenceUnit", "null", "AppointmentWeekOfMonth", "null", "AppointmentStoreAccessType", "null", "Calendar", "null", "CalendarEvent", "null", "CalendarReminder", "null", "CalendarEventAttendee", "null", "ICalendars", "null", "Attendee", "null", "Organizer", "null", "Alarm", "null", "RecurrencePattern", "null", "FreeBusy", "null", "Todo", "null", "Journal", "null", "CalDateTime", "null", "Event", "null", "EventAttendee", "null", "EventReminder", "null", "EventDateTime", "null", "CalendarList", "null", "CalendarListEntry", "null", "AppointmentItem", "null", "ContactItem", "null", "DistListItem", "null", "MeetingItem", "null", "Recipients", "null", "Recipient", "null", "AddressEntry", "null", "AddressEntries", "null", "ExchangeUser", "null", "null", "null", "Windows", "null", "null", "null", "bool", "true"),
            keywords("Contact a0 = null; ContactStore a1 = null; ContactManager a2 = null; ContactInformation a3 = null; ContactPhone a4 = null; ContactEmail a5 = null; ContactAddress a6 = null; ContactJobInfo a7 = null; ContactSignificantOther a8 = null; ContactWebsite a9 = null; ContactDate a10 = null; ContactInstantMessage a11 = null; ContactAnnotation a12 = null; ContactAnnotationStore a13 = null; ContactList a14 = null; ContactPanel a15 = null; ContactFieldType a16 = null; ContactFieldCategory a17 = null; ContactPhoneKind a18 = null; ContactEmailKind a19 = null; ContactAddressKind a20 = null; ContactWebsiteKind a21 = null; ContactDateKind a22 = null; Appointment a23 = null; AppointmentStore a24 = null; AppointmentManager a25 = null; AppointmentCalendar a26 = null; AppointmentInvitee a27 = null; AppointmentRecurrence a28 = null; AppointmentProperties a29 = null; AppointmentDetailsKind a30 = null; AppointmentBusyStatus a31 = null; AppointmentSensitivity a32 = null; AppointmentParticipantRole a33 = null; AppointmentParticipantResponse a34 = null; AppointmentDayOfWeek a35 = null; AppointmentRecurrenceUnit a36 = null; AppointmentWeekOfMonth a37 = null; AppointmentStoreAccessType a38 = null; Calendar a39 = null; CalendarEvent a40 = null; CalendarReminder a41 = null; CalendarEventAttendee a42 = null; ICalendars a43 = null; Attendee a44 = null; Organizer a45 = null; Alarm a46 = null; RecurrencePattern a47 = null; FreeBusy a48 = null; Todo a49 = null; Journal a50 = null; CalDateTime a51 = null; Event a52 = null; EventAttendee a53 = null; EventReminder a54 = null; EventDateTime a55 = null; CalendarList a56 = null; CalendarListEntry a57 = null; AppointmentItem a58 = null; ContactItem a59 = null; DistListItem a60 = null; MeetingItem a61 = null; Recipients a62 = null; Recipient a63 = null; AddressEntry a64 = null; AddressEntries a65 = null; ExchangeUser a66 = null; AppContact a67 = null; Microsoft a68 = null; Windows a69 = null; Plugin a70 = null; Appointments a71 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Contact a0 = null; ContactStore a1 = null; ContactManager a2 = null; ContactInformation a3 = null; ContactPhone a4 = null; ContactEmail a5 = null; ContactAddress a6 = null; ContactJobInfo a7 = null; ContactSignificantOther a8 = null; ContactWebsite a9 = null; ContactDate a10 = null; ContactInstantMessage a11 = null; ContactAnnotation a12 = null; ContactAnnotationStore a13 = null; ContactList a14 = null; ContactPanel a15 = null; ContactFieldType a16 = null; ContactFieldCategory a17 = null; ContactPhoneKind a18 = null; ContactEmailKind a19 = null; ContactAddressKind a20 = null; ContactWebsiteKind a21 = null; ContactDateKind a22 = null; Appointment a23 = null; AppointmentStore a24 = null; AppointmentManager a25 = null; AppointmentCalendar a26 = null; AppointmentInvitee a27 = null; AppointmentRecurrence a28 = null; AppointmentProperties a29 = null; AppointmentDetailsKind a30 = null; AppointmentBusyStatus a31 = null; AppointmentSensitivity a32 = null; AppointmentParticipantRole a33 = null; AppointmentParticipantResponse a34 = null; AppointmentDayOfWeek a35 = null; AppointmentRecurrenceUnit a36 = null; AppointmentWeekOfMonth a37 = null; AppointmentStoreAccessType a38 = null; Calendar a39 = null; CalendarEvent a40 = null; CalendarReminder a41 = null; CalendarEventAttendee a42 = null; ICalendars a43 = null; Attendee a44 = null; Organizer a45 = null; Alarm a46 = null; RecurrencePattern a47 = null; FreeBusy a48 = null; Todo a49 = null; Journal a50 = null; CalDateTime a51 = null; Event a52 = null; EventAttendee a53 = null; EventReminder a54 = null; EventDateTime a55 = null; CalendarList a56 = null; CalendarListEntry a57 = null; AppointmentItem a58 = null; ContactItem a59 = null; DistListItem a60 = null; MeetingItem a61 = null; Recipients a62 = null; Recipient a63 = null; AddressEntry a64 = null; AddressEntries a65 = null; ExchangeUser a66 = null; AppContact a67 = null; Microsoft a68 = null; Windows a69 = null; Plugin a70 = null; Appointments a71 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Contact", "null", "Appointment", "null", "bool", "true"),
            keywords("Contact a = null; Appointment b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Contact a = null; Appointment b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ContactsContract", "null", "CalendarContract", "null", "Contacts", "null", "CommonDataKinds", "null", "Phone", "null", "Email", "null", "StructuredName", "null", "StructuredPostal", "null", "Organization", "null", "Im", "null", "Nickname", "null", "Note", "null", "Photo", "null", "Website", "null", "Identity", "null", "SipAddress", "null", "GroupMembership", "null", "RawContacts", "null", "RawContact", "null", "DataKinds", "null", "Groups", "null", "ContactGroup", "null", "QuickContact", "null", "AggregationExceptions", "null", "DeletedContacts", "null", "DisplayPhoto", "null", "StatusUpdates", "null", "Presence", "null", "StreamItems", "null", "StreamItemPhotos", "null", "ContactOptionsColumns", "null", "ContactColumns", "null", "Calendars", "null", "Events", "null", "Instances", "null", "Attendees", "null", "Reminders", "null", "ExtendedProperties", "null", "CalendarAlerts", "null", "CalendarCache", "null", "Event", "null", "Attendee", "null", "Reminder", "null", "Calendar", "null", "Contact", "null", "VCard", "null", "VCardProperty", "null", "Telephone", "null", "Address", "null", "Birthday", "null", "Anniversary", "null", "Title", "null", "Role", "null", "Categories", "null", "Geo", "null", "Kind", "null", "Gender", "null", "Related", "null", "VEvent", "null", "VTodo", "null", "VJournal", "null", "VFreeBusy", "null", "VTimeZone", "null", "VAlarm", "null", "Organizer", "null", "RecurrenceRule", "null", "EventAttendee", "null", "EventReminder", "null", "EventDateTime", "null", "CalendarList", "null", "CalendarListEntry", "null", "FreeBusyRequest", "null", "FreeBusyResponse", "null", "AclRule", "null", "ContactInfo", "null", "ContactField", "null", "ContactName", "null", "ContactOrganization", "null", "ContactAddress", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ContactsContract a0 = null; CalendarContract a1 = null; Contacts a2 = null; CommonDataKinds a3 = null; Phone a4 = null; Email a5 = null; StructuredName a6 = null; StructuredPostal a7 = null; Organization a8 = null; Im a9 = null; Nickname a10 = null; Note a11 = null; Photo a12 = null; Website a13 = null; Identity a14 = null; SipAddress a15 = null; GroupMembership a16 = null; RawContacts a17 = null; RawContact a18 = null; DataKinds a19 = null; Groups a20 = null; ContactGroup a21 = null; QuickContact a22 = null; AggregationExceptions a23 = null; DeletedContacts a24 = null; DisplayPhoto a25 = null; StatusUpdates a26 = null; Presence a27 = null; StreamItems a28 = null; StreamItemPhotos a29 = null; ContactOptionsColumns a30 = null; ContactColumns a31 = null; Calendars a32 = null; Events a33 = null; Instances a34 = null; Attendees a35 = null; Reminders a36 = null; ExtendedProperties a37 = null; CalendarAlerts a38 = null; CalendarCache a39 = null; Event a40 = null; Attendee a41 = null; Reminder a42 = null; Calendar a43 = null; Contact a44 = null; VCard a45 = null; VCardProperty a46 = null; Telephone a47 = null; Address a48 = null; Birthday a49 = null; Anniversary a50 = null; Title a51 = null; Role a52 = null; Categories a53 = null; Geo a54 = null; Kind a55 = null; Gender a56 = null; Related a57 = null; VEvent a58 = null; VTodo a59 = null; VJournal a60 = null; VFreeBusy a61 = null; VTimeZone a62 = null; VAlarm a63 = null; Organizer a64 = null; RecurrenceRule a65 = null; EventAttendee a66 = null; EventReminder a67 = null; EventDateTime a68 = null; CalendarList a69 = null; CalendarListEntry a70 = null; FreeBusyRequest a71 = null; FreeBusyResponse a72 = null; AclRule a73 = null; ContactInfo a74 = null; ContactField a75 = null; ContactName a76 = null; ContactOrganization a77 = null; ContactAddress a78 = null; AppContact a79 = null; android a80 = null; provider a81 = null; contacts a82 = null; calendar a83 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ContactsContract a0 = null; CalendarContract a1 = null; Contacts a2 = null; CommonDataKinds a3 = null; Phone a4 = null; Email a5 = null; StructuredName a6 = null; StructuredPostal a7 = null; Organization a8 = null; Im a9 = null; Nickname a10 = null; Note a11 = null; Photo a12 = null; Website a13 = null; Identity a14 = null; SipAddress a15 = null; GroupMembership a16 = null; RawContacts a17 = null; RawContact a18 = null; DataKinds a19 = null; Groups a20 = null; ContactGroup a21 = null; QuickContact a22 = null; AggregationExceptions a23 = null; DeletedContacts a24 = null; DisplayPhoto a25 = null; StatusUpdates a26 = null; Presence a27 = null; StreamItems a28 = null; StreamItemPhotos a29 = null; ContactOptionsColumns a30 = null; ContactColumns a31 = null; Calendars a32 = null; Events a33 = null; Instances a34 = null; Attendees a35 = null; Reminders a36 = null; ExtendedProperties a37 = null; CalendarAlerts a38 = null; CalendarCache a39 = null; Event a40 = null; Attendee a41 = null; Reminder a42 = null; Calendar a43 = null; Contact a44 = null; VCard a45 = null; VCardProperty a46 = null; Telephone a47 = null; Address a48 = null; Birthday a49 = null; Anniversary a50 = null; Title a51 = null; Role a52 = null; Categories a53 = null; Geo a54 = null; Kind a55 = null; Gender a56 = null; Related a57 = null; VEvent a58 = null; VTodo a59 = null; VJournal a60 = null; VFreeBusy a61 = null; VTimeZone a62 = null; VAlarm a63 = null; Organizer a64 = null; RecurrenceRule a65 = null; EventAttendee a66 = null; EventReminder a67 = null; EventDateTime a68 = null; CalendarList a69 = null; CalendarListEntry a70 = null; FreeBusyRequest a71 = null; FreeBusyResponse a72 = null; AclRule a73 = null; ContactInfo a74 = null; ContactField a75 = null; ContactName a76 = null; ContactOrganization a77 = null; ContactAddress a78 = null; AppContact a79 = null; android a80 = null; provider a81 = null; contacts a82 = null; calendar a83 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ContactsContract", "null", "CalendarContract", "null", "def", "true"),
            keywords("ContactsContract a = null; CalendarContract b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ContactsContract a = null; CalendarContract b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun contact327ObjcHtmlPythonConfirm() {
        // v0.1.327 contact audit: ObjC CNContact and EKEvent dye; HTML address and time dye as before, Python Calendar stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("CNContact", "nil", "CNMutableContact", "nil", "CNContactStore", "nil", "CNContactFetchRequest", "nil", "CNContactFormatter", "nil", "CNContactProperty", "nil", "CNLabeledValue", "nil", "CNPhoneNumber", "nil", "CNPostalAddress", "nil", "CNMutablePostalAddress", "nil", "CNPostalAddressFormatter", "nil", "CNContactRelation", "nil", "CNSocialProfile", "nil", "CNInstantMessageAddress", "nil", "CNGroup", "nil", "CNMutableGroup", "nil", "CNContainer", "nil", "CNSaveRequest", "nil", "CNContactVCardSerialization", "nil", "CNContactViewController", "nil", "CNContactPickerViewController", "nil", "CNContactPickerDelegate", "nil", "CNContactViewControllerDelegate", "nil", "EKEvent", "nil", "EKEventStore", "nil", "EKCalendar", "nil", "EKCalendarItem", "nil", "EKReminder", "nil", "EKAlarm", "nil", "EKParticipant", "nil", "EKAttendee", "nil", "EKOrganizer", "nil", "EKRecurrenceRule", "nil", "EKRecurrenceEnd", "nil", "EKRecurrenceDayOfWeek", "nil", "EKStructuredLocation", "nil", "EKSource", "nil", "EKCalendarChooser", "nil", "EKEventViewController", "nil", "EKEventEditViewController", "nil", "EKEventEditViewDelegate", "nil", "EKEventViewDelegate", "nil", "EKCalendarChooserDelegate", "nil", "ABAddressBook", "nil", "ABRecord", "nil", "ABPerson", "nil", "ABGroup", "nil", "ABMultiValue", "nil", "Calendar", "nil", "Event", "nil", "Attendee", "nil", "Reminder", "nil", "Contact", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CNContact *a0 = nil; CNMutableContact *a1 = nil; CNContactStore *a2 = nil; CNContactFetchRequest *a3 = nil; CNContactFormatter *a4 = nil; CNContactProperty *a5 = nil; CNLabeledValue *a6 = nil; CNPhoneNumber *a7 = nil; CNPostalAddress *a8 = nil; CNMutablePostalAddress *a9 = nil; CNPostalAddressFormatter *a10 = nil; CNContactRelation *a11 = nil; CNSocialProfile *a12 = nil; CNInstantMessageAddress *a13 = nil; CNGroup *a14 = nil; CNMutableGroup *a15 = nil; CNContainer *a16 = nil; CNSaveRequest *a17 = nil; CNContactVCardSerialization *a18 = nil; CNContactViewController *a19 = nil; CNContactPickerViewController *a20 = nil; CNContactPickerDelegate *a21 = nil; CNContactViewControllerDelegate *a22 = nil; EKEvent *a23 = nil; EKEventStore *a24 = nil; EKCalendar *a25 = nil; EKCalendarItem *a26 = nil; EKReminder *a27 = nil; EKAlarm *a28 = nil; EKParticipant *a29 = nil; EKAttendee *a30 = nil; EKOrganizer *a31 = nil; EKRecurrenceRule *a32 = nil; EKRecurrenceEnd *a33 = nil; EKRecurrenceDayOfWeek *a34 = nil; EKStructuredLocation *a35 = nil; EKSource *a36 = nil; EKCalendarChooser *a37 = nil; EKEventViewController *a38 = nil; EKEventEditViewController *a39 = nil; EKEventEditViewDelegate *a40 = nil; EKEventViewDelegate *a41 = nil; EKCalendarChooserDelegate *a42 = nil; ABAddressBook *a43 = nil; ABRecord *a44 = nil; ABPerson *a45 = nil; ABGroup *a46 = nil; ABMultiValue *a47 = nil; Calendar *a48 = nil; Event *a49 = nil; Attendee *a50 = nil; Reminder *a51 = nil; Contact *a52 = nil; AppContact *a53 = nil; Contacts *a54 = nil; EventKit *a55 = nil; ContactsUI *a56 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CNContact *a0 = nil; CNMutableContact *a1 = nil; CNContactStore *a2 = nil; CNContactFetchRequest *a3 = nil; CNContactFormatter *a4 = nil; CNContactProperty *a5 = nil; CNLabeledValue *a6 = nil; CNPhoneNumber *a7 = nil; CNPostalAddress *a8 = nil; CNMutablePostalAddress *a9 = nil; CNPostalAddressFormatter *a10 = nil; CNContactRelation *a11 = nil; CNSocialProfile *a12 = nil; CNInstantMessageAddress *a13 = nil; CNGroup *a14 = nil; CNMutableGroup *a15 = nil; CNContainer *a16 = nil; CNSaveRequest *a17 = nil; CNContactVCardSerialization *a18 = nil; CNContactViewController *a19 = nil; CNContactPickerViewController *a20 = nil; CNContactPickerDelegate *a21 = nil; CNContactViewControllerDelegate *a22 = nil; EKEvent *a23 = nil; EKEventStore *a24 = nil; EKCalendar *a25 = nil; EKCalendarItem *a26 = nil; EKReminder *a27 = nil; EKAlarm *a28 = nil; EKParticipant *a29 = nil; EKAttendee *a30 = nil; EKOrganizer *a31 = nil; EKRecurrenceRule *a32 = nil; EKRecurrenceEnd *a33 = nil; EKRecurrenceDayOfWeek *a34 = nil; EKStructuredLocation *a35 = nil; EKSource *a36 = nil; EKCalendarChooser *a37 = nil; EKEventViewController *a38 = nil; EKEventEditViewController *a39 = nil; EKEventEditViewDelegate *a40 = nil; EKEventViewDelegate *a41 = nil; EKCalendarChooserDelegate *a42 = nil; ABAddressBook *a43 = nil; ABRecord *a44 = nil; ABPerson *a45 = nil; ABGroup *a46 = nil; ABMultiValue *a47 = nil; Calendar *a48 = nil; Event *a49 = nil; Attendee *a50 = nil; Reminder *a51 = nil; Contact *a52 = nil; AppContact *a53 = nil; Contacts *a54 = nil; EventKit *a55 = nil; ContactsUI *a56 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CNContact", "nil", "EKEvent", "nil", "BOOL", "YES"),
            keywords("CNContact *a = nil; EKEvent *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CNContact *a = nil; EKEvent *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<address", "</address", "<time", "datetime", "</time", "<script", "</script"),
            keywords("<address>home</address><time datetime=\"2026-01-01\">today</time><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"2026-01-01\""),
            strings("<address>home</address><time datetime=\"2026-01-01\">today</time><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<address", "</address"),
            keywords("<address>home</address>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf<String>(),
            strings("<address>home</address>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("import", "import", "Event", "True"),
            keywords("import icalendar\nimport vobject\ncal = Calendar\nev = Event\nc = Contact\nv = vCard\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("import icalendar\nimport vobject\ncal = Calendar\nev = Event\nc = Contact\nv = vCard\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("cal = Calendar\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("cal = Calendar\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Contact = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Contact = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 327\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 327\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 327\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 327\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Contact\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Contact\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 327; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 327; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 327\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 327\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 327\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 327\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 327; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 327; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 327; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 327; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("a", "color"),
            keywords("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; }", SyntaxLanguage.CSS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("Contact true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Contact true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("Contact true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Contact true", SyntaxLanguage.PLAIN)
        )
    }
}
