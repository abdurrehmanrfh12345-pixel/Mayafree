package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class HR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public String S;
    public C7571tR T;
    public Collection U;
    public Iterator V;
    public int W;
    public int X;
    public final /* synthetic */ C7571tR Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HR(C7571tR c7571tR, Context context, String str, CS cs) {
        super(2, cs);
        this.Y = c7571tR;
        this.Z = context;
        this.a0 = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HR) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HR(this.Y, this.Z, this.a0, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e9  */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00e4 -> B:14:0x00e5). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        Object a;
        ArrayList arrayList;
        Iterator it;
        String str;
        Context context;
        C7571tR c7571tR;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.X;
        C7571tR c7571tR2 = this.Y;
        if (i2 == 0) {
            LX2.c(obj);
            int ordinal = c7571tR2.c.ordinal();
            String str2 = this.a0;
            i = 0;
            if (ordinal != 0) {
                if (ordinal == 2) {
                    arrayList = new ArrayList();
                    it = c7571tR2.k.iterator();
                    str = str2;
                    context = this.Z;
                    c7571tR = c7571tR2;
                    if (it.hasNext()) {
                    }
                } else if (ordinal != 3) {
                    return c7571tR2;
                }
            }
            String str3 = c7571tR2.f;
            if (AbstractC2396Xa2.p(str3)) {
                str3 = c7571tR2.e;
            }
            if (AbstractC2396Xa2.p(str3)) {
                C0893Io2 R = AbstractC1564Pa2.R(c7571tR2.g);
                Iterator it2 = R.a.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException("Sequence is empty.");
                }
                str3 = (String) R.b.l(it2.next());
            }
            String p0 = AbstractC1564Pa2.p0(220, str3);
            String d = JY2.d(str2);
            String c = JY2.c(0, c7571tR2.b());
            boolean z = c7571tR2.c == EnumC7821uR.T;
            this.X = 2;
            a = IR.a(this.Z, p0, d, c, z, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i2 == 1) {
            int i3 = this.W;
            Iterator it3 = this.V;
            Collection collection = this.U;
            C7571tR c7571tR3 = this.T;
            String str4 = this.S;
            Context context2 = this.R;
            LX2.c(obj);
            it = it3;
            arrayList = collection;
            c7571tR = c7571tR3;
            str = str4;
            context = context2;
            i = i3;
            Object a2 = obj;
            String str5 = (String) a2;
            if (str5 != null) {
                arrayList.add(str5);
            }
            if (it.hasNext()) {
                Object next = it.next();
                int i4 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                P02 p02 = (P02) next;
                String obj2 = AbstractC1564Pa2.s0(p02.a).toString();
                String obj3 = AbstractC1564Pa2.s0(p02.b).toString();
                if (obj3.length() != 0) {
                    obj2 = AbstractC3830eU.j(obj2, "\n\n", obj3);
                }
                int size = c7571tR.k.size();
                String d2 = JY2.d(str);
                String str6 = i4 + "/" + size;
                if (d2.length() != 0) {
                    str6 = AbstractC3830eU.j(d2, "   ", str6);
                }
                String str7 = str6;
                String c2 = JY2.c(i, c7571tR.b());
                this.R = context;
                this.S = str;
                this.T = c7571tR;
                this.U = arrayList;
                this.V = it;
                this.W = i4;
                this.X = 1;
                a2 = IR.a(context, obj2, str7, c2, false, this);
                if (a2 == enumC7579tT) {
                    return enumC7579tT;
                }
                i = i4;
                String str52 = (String) a2;
                if (str52 != null) {
                }
                if (it.hasNext()) {
                    ArrayList arrayList2 = arrayList;
                    return arrayList2.size() == c7571tR2.k.size() ? C7571tR.a(this.Y, 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, arrayList2, 524287) : c7571tR2;
                }
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            a = obj;
        }
        String str8 = (String) a;
        if (str8 == null) {
            return c7571tR2;
        }
        return C7571tR.a(this.Y, 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, Collections.singletonList(str8), 524287);
    }
}
