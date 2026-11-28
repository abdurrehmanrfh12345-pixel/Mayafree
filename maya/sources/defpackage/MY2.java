package defpackage;

/* loaded from: classes.dex */
public enum MY2 implements InterfaceC7808uN2 {
    TYPE_UNKNOWN(0),
    TYPE_CONTACT_INFO(1),
    TYPE_EMAIL(2),
    TYPE_ISBN(3),
    TYPE_PHONE(4),
    TYPE_PRODUCT(5),
    TYPE_SMS(6),
    TYPE_TEXT(7),
    TYPE_URL(8),
    TYPE_WIFI(9),
    TYPE_GEO(10),
    TYPE_CALENDAR_EVENT(11),
    TYPE_DRIVER_LICENSE(12);

    public final int N;

    MY2(int i) {
        this.N = i;
    }

    @Override // defpackage.InterfaceC7808uN2
    public final int a() {
        return this.N;
    }
}
