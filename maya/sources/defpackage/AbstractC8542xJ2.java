package defpackage;

import android.content.Context;
import android.util.SparseArray;
import androidx.security.crypto.MasterKey;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: xJ2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC8542xJ2 {
    public static final SparseArray a;
    public static final SparseArray b;
    public static final AtomicReference c;
    public static final HashMap d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, LY2.FORMAT_UNKNOWN);
        sparseArray.put(1, LY2.FORMAT_CODE_128);
        sparseArray.put(2, LY2.FORMAT_CODE_39);
        sparseArray.put(4, LY2.FORMAT_CODE_93);
        sparseArray.put(8, LY2.FORMAT_CODABAR);
        sparseArray.put(16, LY2.FORMAT_DATA_MATRIX);
        sparseArray.put(32, LY2.FORMAT_EAN_13);
        sparseArray.put(64, LY2.FORMAT_EAN_8);
        sparseArray.put(128, LY2.FORMAT_ITF);
        sparseArray.put(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, LY2.FORMAT_QR_CODE);
        sparseArray.put(512, LY2.FORMAT_UPC_A);
        sparseArray.put(1024, LY2.FORMAT_UPC_E);
        sparseArray.put(2048, LY2.FORMAT_PDF417);
        sparseArray.put(4096, LY2.FORMAT_AZTEC);
        sparseArray2.put(0, MY2.TYPE_UNKNOWN);
        sparseArray2.put(1, MY2.TYPE_CONTACT_INFO);
        sparseArray2.put(2, MY2.TYPE_EMAIL);
        sparseArray2.put(3, MY2.TYPE_ISBN);
        sparseArray2.put(4, MY2.TYPE_PHONE);
        sparseArray2.put(5, MY2.TYPE_PRODUCT);
        sparseArray2.put(6, MY2.TYPE_SMS);
        sparseArray2.put(7, MY2.TYPE_TEXT);
        sparseArray2.put(8, MY2.TYPE_URL);
        sparseArray2.put(9, MY2.TYPE_WIFI);
        sparseArray2.put(10, MY2.TYPE_GEO);
        sparseArray2.put(11, MY2.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, MY2.TYPE_DRIVER_LICENSE);
        HashMap hashMap = new HashMap();
        d = hashMap;
        hashMap.put(1, Y03.CODE_128);
        hashMap.put(2, Y03.CODE_39);
        hashMap.put(4, Y03.CODE_93);
        hashMap.put(8, Y03.CODABAR);
        hashMap.put(16, Y03.DATA_MATRIX);
        hashMap.put(32, Y03.EAN_13);
        hashMap.put(64, Y03.EAN_8);
        hashMap.put(128, Y03.ITF);
        hashMap.put(Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE), Y03.QR_CODE);
        hashMap.put(512, Y03.UPC_A);
        hashMap.put(1024, Y03.UPC_E);
        hashMap.put(2048, Y03.PDF417);
        hashMap.put(4096, Y03.AZTEC);
    }

    public static Z03 a(C4412go c4412go) {
        c4412go.getClass();
        UT ut = new UT();
        ut.c(d.values());
        C9126ze2 c9126ze2 = new C9126ze2(18, (byte) 0);
        c9126ze2.O = ut.e();
        return new Z03(c9126ze2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, dI2, j13] */
    public static void b(C5221k13 c5221k13, BY2 by2) {
        ?? obj = new Object();
        obj.a = by2;
        c5221k13.b(obj, CY2.ON_DEVICE_BARCODE_LOAD);
    }

    public static boolean c() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context b2 = C0732Ha1.c().b();
        RL2 rl2 = SW2.h;
        boolean z = C4472h20.a(b2, ModuleDescriptor.MODULE_ID) > 0;
        atomicReference.set(Boolean.valueOf(z));
        return z;
    }
}
