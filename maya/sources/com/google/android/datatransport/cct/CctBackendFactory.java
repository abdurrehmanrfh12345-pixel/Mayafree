package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.C2896al;
import defpackage.InterfaceC2348Wo2;
import defpackage.KT;
import defpackage.YB;

/* loaded from: classes.dex */
public class CctBackendFactory {
    public InterfaceC2348Wo2 create(KT kt) {
        Context context = ((C2896al) kt).a;
        C2896al c2896al = (C2896al) kt;
        return new YB(context, c2896al.b, c2896al.c);
    }
}
