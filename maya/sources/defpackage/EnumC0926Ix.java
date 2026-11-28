package defpackage;

/* renamed from: Ix, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0926Ix {
    PENDING_OPEN(false),
    OPENING(true),
    OPEN(true),
    CONFIGURED(true),
    CLOSING(true),
    CLOSED(false),
    RELEASING(true),
    RELEASED(false);

    public final boolean N;

    EnumC0926Ix(boolean z) {
        this.N = z;
    }
}
