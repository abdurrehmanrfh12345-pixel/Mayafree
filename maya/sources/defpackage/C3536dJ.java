package defpackage;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* renamed from: dJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3536dJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5540lJ R;
    public final /* synthetic */ Uri S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3536dJ(C5540lJ c5540lJ, Uri uri, String str, CS cs) {
        super(2, cs);
        this.R = c5540lJ;
        this.S = uri;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3536dJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3536dJ(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        byte[] byteArray;
        C5540lJ c5540lJ = this.R;
        LX2.c(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            InputStream openInputStream = c5540lJ.a.getContentResolver().openInputStream(this.S);
            Throwable th = null;
            try {
                if (openInputStream == null) {
                    VI vi = new VI("Zip file khul nahi paayi.");
                    PZ2.s(openInputStream, null);
                    return vi;
                }
                ZipInputStream zipInputStream = new ZipInputStream(openInputStream instanceof BufferedInputStream ? (BufferedInputStream) openInputStream : new BufferedInputStream(openInputStream, 8192));
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    int i = 0;
                    long j = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (nextEntry != null) {
                        if (linkedHashMap.size() >= 60 || i2 >= 4000) {
                            break;
                        }
                        i2++;
                        String name = nextEntry.getName();
                        if (!nextEntry.isDirectory()) {
                            String f = BI.f(name);
                            if (f != null && BI.c(f)) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(400000, 65536));
                                byte[] bArr = new byte[16384];
                                int i4 = 0;
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read < 0) {
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        break;
                                    }
                                    i4 += read;
                                    if (i4 > 400000) {
                                        byteArray = null;
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, read);
                                }
                                if (byteArray != null && byteArray.length + j <= 1200000) {
                                    j += byteArray.length;
                                    linkedHashMap.put(f, new String(byteArray, GC.a));
                                }
                            }
                            i3++;
                        }
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                        th = null;
                    }
                    PZ2.s(zipInputStream, th);
                    PZ2.s(openInputStream, th);
                    if (linkedHashMap.isEmpty()) {
                        return new VI(AbstractC5894mj.s("Zip me koi padhne layak code file nahi mili", i3 > 0 ? AbstractC5894mj.i(" (", i3, " file chhod di - binary, bahut badi, ya galat path).") : "."));
                    }
                    String str2 = this.T;
                    String obj2 = AbstractC1564Pa2.s0(str2).toString();
                    boolean p = AbstractC2396Xa2.p(obj2);
                    String str3 = obj2;
                    if (p) {
                        str3 = "project";
                    }
                    String g = BI.g(str3);
                    JK jk = c5540lJ.b;
                    jk.getClass();
                    if (new File(jk.j(g), "project.json").exists() || jk.d(g).isDirectory()) {
                        int i5 = 2;
                        while (true) {
                            if (i5 >= 10) {
                                str3 = th;
                                break;
                            }
                            String k = AbstractC4244g8.k(str3, i5, " ");
                            String g2 = BI.g(k);
                            if (!new File(jk.j(g2), "project.json").exists() && !jk.d(g2).isDirectory()) {
                                str3 = k;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (str3 == 0) {
                        return new VI(AbstractC6454oy.g(AbstractC8195vw.o("'", str2, "' naam ke project pehle se hain (aur '", str2, " 2' se '"), str2, " 9' tak bhi). Koi dusra naam batao — main pehle wale ke upar likh nahi sakti."));
                    }
                    FI c = jk.c(str3, "Zip se import kiya hua project.");
                    Set<String> keySet = linkedHashMap.keySet();
                    ArrayList arrayList = new ArrayList();
                    for (String str4 : keySet) {
                        Object l0 = AbstractC1564Pa2.l0(str4, '/', str4);
                        if (!(!l0.equals(str4))) {
                            l0 = th;
                        }
                        if (l0 != null) {
                            arrayList.add(l0);
                        }
                    }
                    Set t0 = SK.t0(arrayList);
                    if (t0.size() == 1) {
                        Set set = t0;
                        if (!AbstractC2396Xa2.p((CharSequence) SK.J(set))) {
                            String str5 = SK.J(set) + "/";
                            Set keySet2 = linkedHashMap.keySet();
                            if (!(keySet2 instanceof Collection) || !keySet2.isEmpty()) {
                                Iterator it = keySet2.iterator();
                                while (it.hasNext()) {
                                    if (!AbstractC2396Xa2.u((String) it.next(), str5, false)) {
                                        break;
                                    }
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(CP0.e(linkedHashMap.size()));
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                linkedHashMap2.put(AbstractC1564Pa2.X(str5, (String) entry.getKey()), entry.getValue());
                            }
                            linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                if (BI.f((String) entry2.getKey()) != null) {
                                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                        }
                    }
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        str = c.a;
                        if (!hasNext) {
                            break;
                        }
                        Map.Entry entry3 = (Map.Entry) it2.next();
                        if (jk.u(str, (String) entry3.getKey(), (String) entry3.getValue())) {
                            i++;
                        } else {
                            i3++;
                        }
                    }
                    if (i == 0) {
                        AbstractC1250Ma0.f(jk.d(str));
                        return new VI("Zip khul gayi par ek bhi file save nahi ho payi - storage bhara ho sakta hai.");
                    }
                    List h = JK.h(jk, str);
                    String e = BI.e(h);
                    if (e == null) {
                        e = c.e;
                    }
                    jk.r(FI.a(c, null, AbstractC2710a03.f(h), e, System.currentTimeMillis(), null, null, null, null, null, null, 8103));
                    return new UI(i, i3, str, c.b);
                } finally {
                }
            } finally {
            }
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "kharab file";
            }
            return new VI("Zip padhi nahi gayi - ".concat(message));
        }
    }
}
