package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* renamed from: dw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3691dw implements InterfaceC6196nw {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C3691dw(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.InterfaceC6196nw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        C2165Uv c2165Uv;
        Integer num;
        switch (this.a) {
            case 0:
                C4193fw c4193fw = (C4193fw) this.b;
                if (c4193fw.g != null) {
                    Object tag = totalCaptureResult.getRequest().getTag();
                    if ((tag instanceof C8380wf2) && (num = (Integer) ((C8380wf2) tag).a.get("Camera2CameraControl")) != null && num.equals(Integer.valueOf(c4193fw.g.hashCode()))) {
                        c2165Uv = c4193fw.g;
                        c4193fw.g = null;
                        if (c2165Uv != null) {
                            return false;
                        }
                        c2165Uv.b(null);
                        return false;
                    }
                }
                c2165Uv = null;
                if (c2165Uv != null) {
                }
                break;
            default:
                H50 h50 = (H50) this.b;
                if (((C2165Uv) h50.f) != null) {
                    Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num2 != null && num2.intValue() == 2) == h50.c) {
                        ((C2165Uv) h50.f).b(null);
                        h50.f = null;
                    }
                }
                return false;
        }
    }
}
