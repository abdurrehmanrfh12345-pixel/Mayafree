package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import defpackage.AbstractBinderC3793eK2;
import defpackage.BinderC3284cI2;
import defpackage.BinderC3387ci1;
import defpackage.FJ2;
import defpackage.InterfaceC2791aK2;
import defpackage.InterfaceC8930ys0;

/* loaded from: classes2.dex */
public class ThickBarcodeScannerCreator extends AbstractBinderC3793eK2 {
    public ThickBarcodeScannerCreator() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // defpackage.InterfaceC4546hK2
    public InterfaceC2791aK2 newBarcodeScanner(InterfaceC8930ys0 interfaceC8930ys0, FJ2 fj2) {
        return new BinderC3284cI2((Context) BinderC3387ci1.i(interfaceC8930ys0), fj2);
    }
}
