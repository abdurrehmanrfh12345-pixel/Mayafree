package defpackage;

/* renamed from: gY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC4351gY2 implements InterfaceC7808uN2 {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    /* JADX INFO: Fake field, exist only in values array */
    JPEG(8),
    BITMAP(4),
    /* JADX INFO: Fake field, exist only in values array */
    CM_SAMPLE_BUFFER_REF(5),
    /* JADX INFO: Fake field, exist only in values array */
    UI_IMAGE(6),
    /* JADX INFO: Fake field, exist only in values array */
    CV_PIXEL_BUFFER_REF(9);

    public final int N;

    EnumC4351gY2(int i) {
        this.N = i;
    }

    @Override // defpackage.InterfaceC7808uN2
    public final int a() {
        return this.N;
    }
}
