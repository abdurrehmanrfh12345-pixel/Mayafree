package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: pn1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC6662pn1 {
    public static final C3605da0[] a = new C3605da0[0];
    public static final C3605da0 b;
    public static final C3789eJ2 c;
    public static final C3789eJ2 d;

    static {
        C3605da0 c3605da0 = new C3605da0(1L, "vision.barcode");
        b = c3605da0;
        C3605da0 c3605da02 = new C3605da0(1L, "vision.custom.ica");
        C3605da0 c3605da03 = new C3605da0(1L, "vision.face");
        C3605da0 c3605da04 = new C3605da0(1L, "vision.ica");
        C3605da0 c3605da05 = new C3605da0(1L, "vision.ocr");
        C3605da0 c3605da06 = new C3605da0(1L, "mlkit.langid");
        C3605da0 c3605da07 = new C3605da0(1L, "mlkit.nlclassifier");
        C3605da0 c3605da08 = new C3605da0(1L, "tflite_dynamite");
        C3605da0 c3605da09 = new C3605da0(1L, "mlkit.barcode.ui");
        C3605da0 c3605da010 = new C3605da0(1L, "mlkit.smartreply");
        C3874ef c3874ef = new C3874ef(14, (byte) 0);
        c3874ef.q("barcode", c3605da0);
        c3874ef.q("custom_ica", c3605da02);
        c3874ef.q("face", c3605da03);
        c3874ef.q("ica", c3605da04);
        c3874ef.q("ocr", c3605da05);
        c3874ef.q("langid", c3605da06);
        c3874ef.q("nlclassifier", c3605da07);
        c3874ef.q("tflite_dynamite", c3605da08);
        c3874ef.q("barcode_ui", c3605da09);
        c3874ef.q("smart_reply", c3605da010);
        C9038zI2 c9038zI2 = (C9038zI2) c3874ef.Q;
        if (c9038zI2 != null) {
            throw c9038zI2.a();
        }
        C3789eJ2 a2 = C3789eJ2.a(c3874ef.O, (Object[]) c3874ef.P, c3874ef);
        C9038zI2 c9038zI22 = (C9038zI2) c3874ef.Q;
        if (c9038zI22 != null) {
            throw c9038zI22.a();
        }
        c = a2;
        C3874ef c3874ef2 = new C3874ef(14, (byte) 0);
        c3874ef2.q("com.google.android.gms.vision.barcode", c3605da0);
        c3874ef2.q("com.google.android.gms.vision.custom.ica", c3605da02);
        c3874ef2.q("com.google.android.gms.vision.face", c3605da03);
        c3874ef2.q("com.google.android.gms.vision.ica", c3605da04);
        c3874ef2.q("com.google.android.gms.vision.ocr", c3605da05);
        c3874ef2.q("com.google.android.gms.mlkit.langid", c3605da06);
        c3874ef2.q("com.google.android.gms.mlkit.nlclassifier", c3605da07);
        c3874ef2.q("com.google.android.gms.tflite_dynamite", c3605da08);
        c3874ef2.q("com.google.android.gms.mlkit_smartreply", c3605da010);
        C9038zI2 c9038zI23 = (C9038zI2) c3874ef2.Q;
        if (c9038zI23 != null) {
            throw c9038zI23.a();
        }
        C3789eJ2 a3 = C3789eJ2.a(c3874ef2.O, (Object[]) c3874ef2.P, c3874ef2);
        C9038zI2 c9038zI24 = (C9038zI2) c3874ef2.Q;
        if (c9038zI24 != null) {
            throw c9038zI24.a();
        }
        d = a3;
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [Aj0, UH2] */
    public static void a(Context context, List list) {
        C2966b13 b2;
        C0247Cj0.b.getClass();
        if (C0247Cj0.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        C3605da0[] b3 = b(c, list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RW2(b3, 0));
        AbstractC8082vT2.g("APIs must not be empty.", !arrayList.isEmpty());
        ?? abstractC0039Aj0 = new AbstractC0039Aj0(context, UH2.j, InterfaceC1365Nd.a, C9144zj0.b);
        C6124ne a2 = C6124ne.a(arrayList, true);
        if (a2.N.isEmpty()) {
            C1152Lb1 c1152Lb1 = new C1152Lb1(0, false);
            b2 = new C2966b13();
            b2.h(c1152Lb1);
        } else {
            C8909yn c8909yn = new C8909yn();
            c8909yn.R = new C3605da0[]{AbstractC3567dQ2.a};
            c8909yn.O = true;
            c8909yn.P = 27304;
            c8909yn.Q = new TH2(abstractC0039Aj0, a2, 1);
            b2 = abstractC0039Aj0.b(0, c8909yn.c());
        }
        C3180bt0 c3180bt0 = new C3180bt0(21);
        b2.getClass();
        b2.a(AbstractC6135ng2.a, c3180bt0);
    }

    public static C3605da0[] b(C3789eJ2 c3789eJ2, List list) {
        C3605da0[] c3605da0Arr = new C3605da0[list.size()];
        for (int i = 0; i < list.size(); i++) {
            C3605da0 c3605da0 = (C3605da0) c3789eJ2.get(list.get(i));
            AbstractC8082vT2.k(c3605da0);
            c3605da0Arr[i] = c3605da0;
        }
        return c3605da0Arr;
    }
}
