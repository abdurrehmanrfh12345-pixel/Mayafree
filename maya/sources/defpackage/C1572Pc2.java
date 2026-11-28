package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: Pc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1572Pc2 {
    public final String g;
    public final C8356wZ2 h;
    public final C7199rx i;
    public final C4804iM1 j;
    public final int k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public C1917Sl q;
    public final C8349wY s;
    public final C4862ib v;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final C3160bo0 t = new C3160bo0(16);
    public final C2258Vs0 u = new C2258Vs0(15);

    public C1572Pc2(Context context, String str, C4452gy c4452gy, C8356wZ2 c8356wZ2) {
        List list;
        CameraCharacteristics.Key key;
        boolean z;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        str.getClass();
        this.g = str;
        c8356wZ2.getClass();
        this.h = c8356wZ2;
        this.j = new C4804iM1(26);
        this.s = C8349wY.b(context);
        try {
            C7199rx b = c4452gy.b(str);
            this.i = b;
            Integer num = (Integer) b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.k = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) b.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 3) {
                        this.l = true;
                    } else if (i == 6) {
                        this.m = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i == 16) {
                        this.p = true;
                    }
                }
            }
            this.v = new C4862ib(this.i);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C1676Qc2 c1676Qc2 = new C1676Qc2();
            EnumC1780Rc2 enumC1780Rc2 = EnumC1780Rc2.MAXIMUM;
            AbstractC8232w42.j(1, enumC1780Rc2, 0L, c1676Qc2);
            C1676Qc2 e = AbstractC8232w42.e(arrayList2, c1676Qc2);
            AbstractC8232w42.j(3, enumC1780Rc2, 0L, e);
            C1676Qc2 e2 = AbstractC8232w42.e(arrayList2, e);
            AbstractC8232w42.j(2, enumC1780Rc2, 0L, e2);
            C1676Qc2 e3 = AbstractC8232w42.e(arrayList2, e2);
            EnumC1780Rc2 enumC1780Rc22 = EnumC1780Rc2.PREVIEW;
            e3.a(new C1293Ml(1, enumC1780Rc22, 0L));
            AbstractC8232w42.j(3, enumC1780Rc2, 0L, e3);
            C1676Qc2 e4 = AbstractC8232w42.e(arrayList2, e3);
            e4.a(new C1293Ml(2, enumC1780Rc22, 0L));
            AbstractC8232w42.j(3, enumC1780Rc2, 0L, e4);
            C1676Qc2 e5 = AbstractC8232w42.e(arrayList2, e4);
            e5.a(new C1293Ml(1, enumC1780Rc22, 0L));
            AbstractC8232w42.j(1, enumC1780Rc22, 0L, e5);
            C1676Qc2 e6 = AbstractC8232w42.e(arrayList2, e5);
            e6.a(new C1293Ml(1, enumC1780Rc22, 0L));
            AbstractC8232w42.j(2, enumC1780Rc22, 0L, e6);
            C1676Qc2 e7 = AbstractC8232w42.e(arrayList2, e6);
            e7.a(new C1293Ml(1, enumC1780Rc22, 0L));
            e7.a(new C1293Ml(2, enumC1780Rc22, 0L));
            AbstractC8232w42.j(3, enumC1780Rc2, 0L, e7);
            arrayList2.add(e7);
            arrayList.addAll(arrayList2);
            int i2 = this.k;
            EnumC1780Rc2 enumC1780Rc23 = EnumC1780Rc2.RECORD;
            if (i2 == 0 || i2 == 1 || i2 == 3) {
                ArrayList arrayList3 = new ArrayList();
                C1676Qc2 c1676Qc22 = new C1676Qc2();
                c1676Qc22.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc23, 0L, c1676Qc22);
                C1676Qc2 e8 = AbstractC8232w42.e(arrayList3, c1676Qc22);
                e8.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc23, 0L, e8);
                C1676Qc2 e9 = AbstractC8232w42.e(arrayList3, e8);
                e9.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc23, 0L, e9);
                C1676Qc2 e10 = AbstractC8232w42.e(arrayList3, e9);
                e10.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e10.a(new C1293Ml(1, enumC1780Rc23, 0L));
                AbstractC8232w42.j(3, enumC1780Rc23, 0L, e10);
                C1676Qc2 e11 = AbstractC8232w42.e(arrayList3, e10);
                e11.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e11.a(new C1293Ml(2, enumC1780Rc23, 0L));
                AbstractC8232w42.j(3, enumC1780Rc23, 0L, e11);
                C1676Qc2 e12 = AbstractC8232w42.e(arrayList3, e11);
                e12.a(new C1293Ml(2, enumC1780Rc22, 0L));
                e12.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(3, enumC1780Rc2, 0L, e12);
                arrayList3.add(e12);
                arrayList.addAll(arrayList3);
            }
            EnumC1780Rc2 enumC1780Rc24 = EnumC1780Rc2.VGA;
            if (i2 == 1 || i2 == 3) {
                ArrayList arrayList4 = new ArrayList();
                C1676Qc2 c1676Qc23 = new C1676Qc2();
                c1676Qc23.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc2, 0L, c1676Qc23);
                C1676Qc2 e13 = AbstractC8232w42.e(arrayList4, c1676Qc23);
                e13.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e13);
                C1676Qc2 e14 = AbstractC8232w42.e(arrayList4, e13);
                e14.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e14);
                C1676Qc2 e15 = AbstractC8232w42.e(arrayList4, e14);
                e15.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e15.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(3, enumC1780Rc2, 0L, e15);
                C1676Qc2 e16 = AbstractC8232w42.e(arrayList4, e15);
                e16.a(new C1293Ml(2, enumC1780Rc24, 0L));
                e16.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e16);
                C1676Qc2 e17 = AbstractC8232w42.e(arrayList4, e16);
                e17.a(new C1293Ml(2, enumC1780Rc24, 0L));
                e17.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e17);
                arrayList4.add(e17);
                arrayList.addAll(arrayList4);
            }
            if (this.l) {
                ArrayList arrayList5 = new ArrayList();
                C1676Qc2 c1676Qc24 = new C1676Qc2();
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, c1676Qc24);
                C1676Qc2 e18 = AbstractC8232w42.e(arrayList5, c1676Qc24);
                e18.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e18);
                C1676Qc2 e19 = AbstractC8232w42.e(arrayList5, e18);
                e19.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e19);
                C1676Qc2 e20 = AbstractC8232w42.e(arrayList5, e19);
                e20.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e20.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e20);
                C1676Qc2 e21 = AbstractC8232w42.e(arrayList5, e20);
                e21.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e21.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e21);
                C1676Qc2 e22 = AbstractC8232w42.e(arrayList5, e21);
                e22.a(new C1293Ml(2, enumC1780Rc22, 0L));
                e22.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e22);
                C1676Qc2 e23 = AbstractC8232w42.e(arrayList5, e22);
                e23.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e23.a(new C1293Ml(3, enumC1780Rc2, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e23);
                C1676Qc2 e24 = AbstractC8232w42.e(arrayList5, e23);
                e24.a(new C1293Ml(2, enumC1780Rc22, 0L));
                e24.a(new C1293Ml(3, enumC1780Rc2, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e24);
                arrayList5.add(e24);
                arrayList.addAll(arrayList5);
            }
            if (this.m && i2 == 0) {
                ArrayList arrayList6 = new ArrayList();
                C1676Qc2 c1676Qc25 = new C1676Qc2();
                c1676Qc25.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc2, 0L, c1676Qc25);
                C1676Qc2 e25 = AbstractC8232w42.e(arrayList6, c1676Qc25);
                e25.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e25);
                C1676Qc2 e26 = AbstractC8232w42.e(arrayList6, e25);
                e26.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e26);
                arrayList6.add(e26);
                arrayList.addAll(arrayList6);
            }
            if (i2 == 3) {
                ArrayList arrayList7 = new ArrayList();
                C1676Qc2 c1676Qc26 = new C1676Qc2();
                c1676Qc26.a(new C1293Ml(1, enumC1780Rc22, 0L));
                c1676Qc26.a(new C1293Ml(1, enumC1780Rc24, 0L));
                c1676Qc26.a(new C1293Ml(2, enumC1780Rc2, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, c1676Qc26);
                C1676Qc2 e27 = AbstractC8232w42.e(arrayList7, c1676Qc26);
                e27.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e27.a(new C1293Ml(1, enumC1780Rc24, 0L));
                e27.a(new C1293Ml(3, enumC1780Rc2, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e27);
                arrayList7.add(e27);
                arrayList.addAll(arrayList7);
            }
            ArrayList arrayList8 = this.a;
            arrayList8.addAll(arrayList);
            if (((L60) this.j.O) == null) {
                list = new ArrayList();
            } else {
                C1676Qc2 c1676Qc27 = L60.a;
                String str2 = Build.DEVICE;
                boolean z2 = "heroqltevzw".equalsIgnoreCase(str2) || "heroqltetmo".equalsIgnoreCase(str2);
                C1676Qc2 c1676Qc28 = L60.a;
                if (z2) {
                    ArrayList arrayList9 = new ArrayList();
                    list = arrayList9;
                    if (this.g.equals("1")) {
                        arrayList9.add(c1676Qc28);
                        list = arrayList9;
                    }
                } else {
                    String str3 = Build.BRAND;
                    if (!"samsung".equalsIgnoreCase(str3) ? false : L60.d.contains(Build.MODEL.toUpperCase(Locale.US))) {
                        ArrayList arrayList10 = new ArrayList();
                        list = arrayList10;
                        if (i2 == 0) {
                            arrayList10.add(c1676Qc28);
                            arrayList10.add(L60.b);
                            list = arrayList10;
                        }
                    } else {
                        list = !"google".equalsIgnoreCase(str3) ? false : L60.e.contains(Build.MODEL.toUpperCase(Locale.US)) ? Collections.singletonList(L60.c) : Collections.emptyList();
                    }
                }
            }
            arrayList8.addAll(list);
            if (this.p) {
                ArrayList arrayList11 = new ArrayList();
                C1676Qc2 c1676Qc29 = new C1676Qc2();
                EnumC1780Rc2 enumC1780Rc25 = EnumC1780Rc2.ULTRA_MAXIMUM;
                c1676Qc29.a(new C1293Ml(2, enumC1780Rc25, 0L));
                c1676Qc29.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc23, 0L, c1676Qc29);
                C1676Qc2 e28 = AbstractC8232w42.e(arrayList11, c1676Qc29);
                e28.a(new C1293Ml(3, enumC1780Rc25, 0L));
                e28.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc23, 0L, e28);
                C1676Qc2 e29 = AbstractC8232w42.e(arrayList11, e28);
                e29.a(new C1293Ml(4, enumC1780Rc25, 0L));
                e29.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc23, 0L, e29);
                C1676Qc2 e30 = AbstractC8232w42.e(arrayList11, e29);
                e30.a(new C1293Ml(2, enumC1780Rc25, 0L));
                e30.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(3, enumC1780Rc2, 0L, e30);
                C1676Qc2 e31 = AbstractC8232w42.e(arrayList11, e30);
                e31.a(new C1293Ml(3, enumC1780Rc25, 0L));
                e31.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(3, enumC1780Rc2, 0L, e31);
                C1676Qc2 e32 = AbstractC8232w42.e(arrayList11, e31);
                e32.a(new C1293Ml(4, enumC1780Rc25, 0L));
                e32.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(3, enumC1780Rc2, 0L, e32);
                C1676Qc2 e33 = AbstractC8232w42.e(arrayList11, e32);
                e33.a(new C1293Ml(2, enumC1780Rc25, 0L));
                e33.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e33);
                C1676Qc2 e34 = AbstractC8232w42.e(arrayList11, e33);
                e34.a(new C1293Ml(3, enumC1780Rc25, 0L));
                e34.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e34);
                C1676Qc2 e35 = AbstractC8232w42.e(arrayList11, e34);
                e35.a(new C1293Ml(4, enumC1780Rc25, 0L));
                e35.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e35);
                C1676Qc2 e36 = AbstractC8232w42.e(arrayList11, e35);
                e36.a(new C1293Ml(2, enumC1780Rc25, 0L));
                e36.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e36);
                C1676Qc2 e37 = AbstractC8232w42.e(arrayList11, e36);
                e37.a(new C1293Ml(3, enumC1780Rc25, 0L));
                e37.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e37);
                C1676Qc2 e38 = AbstractC8232w42.e(arrayList11, e37);
                e38.a(new C1293Ml(4, enumC1780Rc25, 0L));
                e38.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(4, enumC1780Rc2, 0L, e38);
                arrayList11.add(e38);
                this.b.addAll(arrayList11);
            }
            boolean hasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.n = hasSystemFeature;
            EnumC1780Rc2 enumC1780Rc26 = EnumC1780Rc2.s1440p;
            if (hasSystemFeature) {
                ArrayList arrayList12 = new ArrayList();
                C1676Qc2 c1676Qc210 = new C1676Qc2();
                AbstractC8232w42.j(2, enumC1780Rc26, 0L, c1676Qc210);
                C1676Qc2 e39 = AbstractC8232w42.e(arrayList12, c1676Qc210);
                AbstractC8232w42.j(1, enumC1780Rc26, 0L, e39);
                C1676Qc2 e40 = AbstractC8232w42.e(arrayList12, e39);
                AbstractC8232w42.j(3, enumC1780Rc26, 0L, e40);
                C1676Qc2 e41 = AbstractC8232w42.e(arrayList12, e40);
                EnumC1780Rc2 enumC1780Rc27 = EnumC1780Rc2.s720p;
                e41.a(new C1293Ml(2, enumC1780Rc27, 0L));
                AbstractC8232w42.j(3, enumC1780Rc26, 0L, e41);
                C1676Qc2 e42 = AbstractC8232w42.e(arrayList12, e41);
                e42.a(new C1293Ml(1, enumC1780Rc27, 0L));
                AbstractC8232w42.j(3, enumC1780Rc26, 0L, e42);
                C1676Qc2 e43 = AbstractC8232w42.e(arrayList12, e42);
                e43.a(new C1293Ml(2, enumC1780Rc27, 0L));
                AbstractC8232w42.j(2, enumC1780Rc26, 0L, e43);
                C1676Qc2 e44 = AbstractC8232w42.e(arrayList12, e43);
                e44.a(new C1293Ml(2, enumC1780Rc27, 0L));
                AbstractC8232w42.j(1, enumC1780Rc26, 0L, e44);
                C1676Qc2 e45 = AbstractC8232w42.e(arrayList12, e44);
                e45.a(new C1293Ml(1, enumC1780Rc27, 0L));
                AbstractC8232w42.j(2, enumC1780Rc26, 0L, e45);
                C1676Qc2 e46 = AbstractC8232w42.e(arrayList12, e45);
                e46.a(new C1293Ml(1, enumC1780Rc27, 0L));
                AbstractC8232w42.j(1, enumC1780Rc26, 0L, e46);
                arrayList12.add(e46);
                this.c.addAll(arrayList12);
            }
            if (this.v.O) {
                ArrayList arrayList13 = new ArrayList();
                C1676Qc2 c1676Qc211 = new C1676Qc2();
                AbstractC8232w42.j(1, enumC1780Rc2, 0L, c1676Qc211);
                C1676Qc2 e47 = AbstractC8232w42.e(arrayList13, c1676Qc211);
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e47);
                C1676Qc2 e48 = AbstractC8232w42.e(arrayList13, e47);
                e48.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(3, enumC1780Rc2, 0L, e48);
                C1676Qc2 e49 = AbstractC8232w42.e(arrayList13, e48);
                e49.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e49);
                C1676Qc2 e50 = AbstractC8232w42.e(arrayList13, e49);
                e50.a(new C1293Ml(2, enumC1780Rc22, 0L));
                AbstractC8232w42.j(2, enumC1780Rc2, 0L, e50);
                C1676Qc2 e51 = AbstractC8232w42.e(arrayList13, e50);
                e51.a(new C1293Ml(1, enumC1780Rc22, 0L));
                AbstractC8232w42.j(1, enumC1780Rc23, 0L, e51);
                C1676Qc2 e52 = AbstractC8232w42.e(arrayList13, e51);
                e52.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e52.a(new C1293Ml(1, enumC1780Rc23, 0L));
                AbstractC8232w42.j(2, enumC1780Rc23, 0L, e52);
                C1676Qc2 e53 = AbstractC8232w42.e(arrayList13, e52);
                e53.a(new C1293Ml(1, enumC1780Rc22, 0L));
                e53.a(new C1293Ml(1, enumC1780Rc23, 0L));
                AbstractC8232w42.j(3, enumC1780Rc23, 0L, e53);
                arrayList13.add(e53);
                this.e.addAll(arrayList13);
            }
            C7199rx c7199rx = this.i;
            C2641Zk c2641Zk = AbstractC1356Na2.a;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 33) {
                key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                long[] jArr = (long[]) c7199rx.a(key);
                if (jArr != null && jArr.length != 0) {
                    z = true;
                    this.o = z;
                    if (z && i3 >= 33) {
                        ArrayList arrayList14 = new ArrayList();
                        C1676Qc2 c1676Qc212 = new C1676Qc2();
                        AbstractC8232w42.j(1, enumC1780Rc26, 4L, c1676Qc212);
                        C1676Qc2 e54 = AbstractC8232w42.e(arrayList14, c1676Qc212);
                        AbstractC8232w42.j(2, enumC1780Rc26, 4L, e54);
                        C1676Qc2 e55 = AbstractC8232w42.e(arrayList14, e54);
                        AbstractC8232w42.j(1, enumC1780Rc23, 3L, e55);
                        C1676Qc2 e56 = AbstractC8232w42.e(arrayList14, e55);
                        AbstractC8232w42.j(2, enumC1780Rc23, 3L, e56);
                        C1676Qc2 e57 = AbstractC8232w42.e(arrayList14, e56);
                        AbstractC8232w42.j(3, enumC1780Rc2, 2L, e57);
                        C1676Qc2 e58 = AbstractC8232w42.e(arrayList14, e57);
                        AbstractC8232w42.j(2, enumC1780Rc2, 2L, e58);
                        C1676Qc2 e59 = AbstractC8232w42.e(arrayList14, e58);
                        e59.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        AbstractC8232w42.j(3, enumC1780Rc2, 2L, e59);
                        C1676Qc2 e60 = AbstractC8232w42.e(arrayList14, e59);
                        e60.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        AbstractC8232w42.j(2, enumC1780Rc2, 2L, e60);
                        C1676Qc2 e61 = AbstractC8232w42.e(arrayList14, e60);
                        e61.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        AbstractC8232w42.j(1, enumC1780Rc23, 3L, e61);
                        C1676Qc2 e62 = AbstractC8232w42.e(arrayList14, e61);
                        e62.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        AbstractC8232w42.j(2, enumC1780Rc23, 3L, e62);
                        C1676Qc2 e63 = AbstractC8232w42.e(arrayList14, e62);
                        e63.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        AbstractC8232w42.j(2, enumC1780Rc22, 1L, e63);
                        C1676Qc2 e64 = AbstractC8232w42.e(arrayList14, e63);
                        e64.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        e64.a(new C1293Ml(1, enumC1780Rc23, 3L));
                        AbstractC8232w42.j(3, enumC1780Rc23, 2L, e64);
                        C1676Qc2 e65 = AbstractC8232w42.e(arrayList14, e64);
                        e65.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        e65.a(new C1293Ml(2, enumC1780Rc23, 3L));
                        AbstractC8232w42.j(3, enumC1780Rc23, 2L, e65);
                        C1676Qc2 e66 = AbstractC8232w42.e(arrayList14, e65);
                        e66.a(new C1293Ml(1, enumC1780Rc22, 1L));
                        e66.a(new C1293Ml(2, enumC1780Rc22, 1L));
                        AbstractC8232w42.j(3, enumC1780Rc2, 2L, e66);
                        arrayList14.add(e66);
                        this.f.addAll(arrayList14);
                    }
                    b();
                }
            }
            z = false;
            this.o = z;
            if (z) {
                ArrayList arrayList142 = new ArrayList();
                C1676Qc2 c1676Qc2122 = new C1676Qc2();
                AbstractC8232w42.j(1, enumC1780Rc26, 4L, c1676Qc2122);
                C1676Qc2 e542 = AbstractC8232w42.e(arrayList142, c1676Qc2122);
                AbstractC8232w42.j(2, enumC1780Rc26, 4L, e542);
                C1676Qc2 e552 = AbstractC8232w42.e(arrayList142, e542);
                AbstractC8232w42.j(1, enumC1780Rc23, 3L, e552);
                C1676Qc2 e562 = AbstractC8232w42.e(arrayList142, e552);
                AbstractC8232w42.j(2, enumC1780Rc23, 3L, e562);
                C1676Qc2 e572 = AbstractC8232w42.e(arrayList142, e562);
                AbstractC8232w42.j(3, enumC1780Rc2, 2L, e572);
                C1676Qc2 e582 = AbstractC8232w42.e(arrayList142, e572);
                AbstractC8232w42.j(2, enumC1780Rc2, 2L, e582);
                C1676Qc2 e592 = AbstractC8232w42.e(arrayList142, e582);
                e592.a(new C1293Ml(1, enumC1780Rc22, 1L));
                AbstractC8232w42.j(3, enumC1780Rc2, 2L, e592);
                C1676Qc2 e602 = AbstractC8232w42.e(arrayList142, e592);
                e602.a(new C1293Ml(1, enumC1780Rc22, 1L));
                AbstractC8232w42.j(2, enumC1780Rc2, 2L, e602);
                C1676Qc2 e612 = AbstractC8232w42.e(arrayList142, e602);
                e612.a(new C1293Ml(1, enumC1780Rc22, 1L));
                AbstractC8232w42.j(1, enumC1780Rc23, 3L, e612);
                C1676Qc2 e622 = AbstractC8232w42.e(arrayList142, e612);
                e622.a(new C1293Ml(1, enumC1780Rc22, 1L));
                AbstractC8232w42.j(2, enumC1780Rc23, 3L, e622);
                C1676Qc2 e632 = AbstractC8232w42.e(arrayList142, e622);
                e632.a(new C1293Ml(1, enumC1780Rc22, 1L));
                AbstractC8232w42.j(2, enumC1780Rc22, 1L, e632);
                C1676Qc2 e642 = AbstractC8232w42.e(arrayList142, e632);
                e642.a(new C1293Ml(1, enumC1780Rc22, 1L));
                e642.a(new C1293Ml(1, enumC1780Rc23, 3L));
                AbstractC8232w42.j(3, enumC1780Rc23, 2L, e642);
                C1676Qc2 e652 = AbstractC8232w42.e(arrayList142, e642);
                e652.a(new C1293Ml(1, enumC1780Rc22, 1L));
                e652.a(new C1293Ml(2, enumC1780Rc23, 3L));
                AbstractC8232w42.j(3, enumC1780Rc23, 2L, e652);
                C1676Qc2 e662 = AbstractC8232w42.e(arrayList142, e652);
                e662.a(new C1293Ml(1, enumC1780Rc22, 1L));
                e662.a(new C1293Ml(2, enumC1780Rc22, 1L));
                AbstractC8232w42.j(3, enumC1780Rc2, 2L, e662);
                arrayList142.add(e662);
                this.f.addAll(arrayList142);
            }
            b();
        } catch (C2944ax e67) {
            throw new Exception(e67);
        }
    }

    public static Size c(StreamConfigurationMap streamConfigurationMap, int i, boolean z) {
        Size[] a;
        Size[] outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        JL jl = new JL(false);
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), jl);
        Size size2 = AbstractC6716q02.a;
        if (z && (a = AbstractC1468Oc2.a(streamConfigurationMap, i)) != null && a.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(a), jl);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), jl);
    }

    public static int e(Range range, Range range2) {
        AbstractC9082zT2.h("Ranges must not intersect", (range.contains((Range) range2.getUpper()) || range.contains((Range) range2.getLower())) ? false : true);
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int f(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public final boolean a(C1190Ll c1190Ll, List list) {
        List list2;
        HashMap hashMap = this.d;
        if (hashMap.containsKey(c1190Ll)) {
            list2 = (List) hashMap.get(c1190Ll);
        } else {
            ArrayList arrayList = new ArrayList();
            int i = c1190Ll.b;
            int i2 = c1190Ll.a;
            if (i == 8) {
                if (i2 != 1) {
                    ArrayList arrayList2 = this.a;
                    if (i2 != 2) {
                        arrayList.addAll(arrayList2);
                    } else {
                        arrayList.addAll(this.b);
                        arrayList.addAll(arrayList2);
                    }
                } else {
                    arrayList = this.c;
                }
            } else if (i == 10 && i2 == 0) {
                arrayList.addAll(this.e);
            }
            hashMap.put(c1190Ll, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = ((C1676Qc2) it.next()).c(list) != null;
            if (z) {
                break;
            }
        }
        return z;
    }

    public final void b() {
        Size size;
        Size size2;
        int parseInt;
        CamcorderProfile camcorderProfile;
        CamcorderProfile camcorderProfile2;
        Size e = this.s.e();
        try {
            parseInt = Integer.parseInt(this.g);
            this.h.getClass();
            camcorderProfile = null;
            camcorderProfile2 = CamcorderProfile.hasProfile(parseInt, 1) ? CamcorderProfile.get(parseInt, 1) : null;
        } catch (NumberFormatException unused) {
            Size[] outputSizes = ((StreamConfigurationMap) ((C2258Vs0) this.i.b().O).O).getOutputSizes(MediaRecorder.class);
            if (outputSizes != null) {
                Arrays.sort(outputSizes, new JL(true));
                int length = outputSizes.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        size = AbstractC6716q02.d;
                        break;
                    }
                    Size size3 = outputSizes[i];
                    int width = size3.getWidth();
                    Size size4 = AbstractC6716q02.f;
                    if (width <= size4.getWidth() && size3.getHeight() <= size4.getHeight()) {
                        size = size3;
                        break;
                    }
                    i++;
                }
            } else {
                size = AbstractC6716q02.d;
            }
        }
        if (camcorderProfile2 != null) {
            size2 = new Size(camcorderProfile2.videoFrameWidth, camcorderProfile2.videoFrameHeight);
            this.q = new C1917Sl(AbstractC6716q02.c, new HashMap(), e, new HashMap(), size2, new HashMap(), new HashMap());
        }
        size = AbstractC6716q02.d;
        if (CamcorderProfile.hasProfile(parseInt, 10)) {
            camcorderProfile = CamcorderProfile.get(parseInt, 10);
        } else if (CamcorderProfile.hasProfile(parseInt, 8)) {
            camcorderProfile = CamcorderProfile.get(parseInt, 8);
        } else if (CamcorderProfile.hasProfile(parseInt, 12)) {
            camcorderProfile = CamcorderProfile.get(parseInt, 12);
        } else if (CamcorderProfile.hasProfile(parseInt, 6)) {
            camcorderProfile = CamcorderProfile.get(parseInt, 6);
        } else if (CamcorderProfile.hasProfile(parseInt, 5)) {
            camcorderProfile = CamcorderProfile.get(parseInt, 5);
        } else if (CamcorderProfile.hasProfile(parseInt, 4)) {
            camcorderProfile = CamcorderProfile.get(parseInt, 4);
        }
        if (camcorderProfile != null) {
            size = new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        }
        size2 = size;
        this.q = new C1917Sl(AbstractC6716q02.c, new HashMap(), e, new HashMap(), size2, new HashMap(), new HashMap());
    }

    public final List d(C1190Ll c1190Ll, List list) {
        C2641Zk c2641Zk = AbstractC1356Na2.a;
        if (c1190Ll.a == 0 && c1190Ll.b == 8) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                List c = ((C1676Qc2) it.next()).c(list);
                if (c != null) {
                    return c;
                }
            }
        }
        return null;
    }

    public final Pair g(int i, ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3, int i2, HashMap hashMap, HashMap hashMap2) {
        int i3;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1082Kk c1082Kk = (C1082Kk) it.next();
            arrayList4.add(c1082Kk.a);
            if (hashMap != null) {
                hashMap.put(Integer.valueOf(arrayList4.size() - 1), c1082Kk);
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            Size size = (Size) list.get(i4);
            InterfaceC6683ps2 interfaceC6683ps2 = (InterfaceC6683ps2) arrayList2.get(((Integer) arrayList3.get(i4)).intValue());
            int n = interfaceC6683ps2.n();
            arrayList4.add(C1293Ml.a(i, n, size, h(n)));
            if (hashMap2 != null) {
                hashMap2.put(Integer.valueOf(arrayList4.size() - 1), interfaceC6683ps2);
            }
            try {
                i3 = (int) (1.0E9d / ((StreamConfigurationMap) this.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(interfaceC6683ps2.n(), size));
            } catch (Exception unused) {
                i3 = 0;
            }
            i2 = Math.min(i2, i3);
        }
        return new Pair(arrayList4, Integer.valueOf(i2));
    }

    public final C1917Sl h(int i) {
        CameraCharacteristics.Key key;
        ArrayList arrayList = this.r;
        if (!arrayList.contains(Integer.valueOf(i))) {
            i(this.q.b, AbstractC6716q02.e, i);
            i(this.q.d, AbstractC6716q02.g, i);
            Map map = this.q.f;
            C7199rx c7199rx = this.i;
            Size c = c((StreamConfigurationMap) ((C2258Vs0) c7199rx.b().O).O, i, true);
            if (c != null) {
                map.put(Integer.valueOf(i), c);
            }
            Map map2 = this.q.g;
            if (Build.VERSION.SDK_INT >= 31 && this.p) {
                key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION;
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) c7199rx.a(key);
                if (streamConfigurationMap != null) {
                    map2.put(Integer.valueOf(i), c(streamConfigurationMap, i, true));
                }
            }
            arrayList.add(Integer.valueOf(i));
        }
        return this.q;
    }

    public final void i(Map map, Size size, int i) {
        if (this.n) {
            Size c = c((StreamConfigurationMap) ((C2258Vs0) this.i.b().O).O, i, false);
            Integer valueOf = Integer.valueOf(i);
            if (c != null) {
                size = (Size) Collections.min(Arrays.asList(size, c), new JL(false));
            }
            map.put(valueOf, size);
        }
    }
}
