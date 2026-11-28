package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import defpackage.AJ2;
import defpackage.AL2;
import defpackage.AbstractC4036fI2;
import defpackage.AbstractC5785mH2;
import defpackage.AbstractC8082vT2;
import defpackage.C0143Bj0;
import defpackage.C0247Cj0;
import defpackage.C1121Kt2;
import defpackage.C2526Yh0;
import defpackage.C3034bI2;
import defpackage.C3605da0;
import defpackage.C4138fi0;
import defpackage.C5809mN2;
import defpackage.C6402ol;
import defpackage.C6583pT2;
import defpackage.C7038rI2;
import defpackage.C7284sH2;
import defpackage.C7312sO2;
import defpackage.C8313wP;
import defpackage.C9126ze2;
import defpackage.InterfaceC0351Dj0;
import defpackage.InterfaceC0455Ej0;
import defpackage.InterfaceC1469Od;
import defpackage.InterfaceC8413wo;
import defpackage.InterfaceC8430ws0;
import defpackage.RunnableC3353ca;
import defpackage.ServiceConnectionC8054vM2;
import defpackage.TW2;
import defpackage.YY2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class a implements InterfaceC1469Od {
    public static final C3605da0[] y = new C3605da0[0];
    public volatile String a;
    public C4138fi0 b;
    public final Context c;
    public final YY2 d;
    public final AJ2 e;
    public final Object f;
    public final Object g;
    public C7038rI2 h;
    public InterfaceC8413wo i;
    public IInterface j;
    public final ArrayList k;
    public ServiceConnectionC8054vM2 l;
    public int m;
    public final C1121Kt2 n;
    public final C9126ze2 o;
    public final int p;
    public final String q;
    public volatile String r;
    public C8313wP s;
    public boolean t;
    public volatile C6583pT2 u;
    public final AtomicInteger v;
    public final Set w;
    public final Account x;

    public a(Context context, Looper looper, int i, C6402ol c6402ol, InterfaceC0351Dj0 interfaceC0351Dj0, InterfaceC0455Ej0 interfaceC0455Ej0) {
        synchronized (YY2.h) {
            try {
                if (YY2.i == null) {
                    YY2.i = new YY2(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        YY2 yy2 = YY2.i;
        Object obj = C0143Bj0.c;
        AbstractC8082vT2.k(interfaceC0351Dj0);
        AbstractC8082vT2.k(interfaceC0455Ej0);
        C1121Kt2 c1121Kt2 = new C1121Kt2(interfaceC0351Dj0);
        C9126ze2 c9126ze2 = new C9126ze2(interfaceC0455Ej0, 11);
        String str = (String) c6402ol.R;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = 1;
        this.s = null;
        this.t = false;
        this.u = null;
        this.v = new AtomicInteger(0);
        AbstractC8082vT2.l(context, "Context must not be null");
        this.c = context;
        AbstractC8082vT2.l(looper, "Looper must not be null");
        AbstractC8082vT2.l(yy2, "Supervisor must not be null");
        this.d = yy2;
        this.e = new AJ2(this, looper);
        this.p = i;
        this.n = c1121Kt2;
        this.o = c9126ze2;
        this.q = str;
        this.x = (Account) c6402ol.N;
        Set set = (Set) c6402ol.P;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.w = set;
    }

    public static /* bridge */ /* synthetic */ boolean u(a aVar, int i, int i2, IInterface iInterface) {
        synchronized (aVar.f) {
            try {
                if (aVar.m != i) {
                    return false;
                }
                aVar.v(i2, iInterface);
                return true;
            } finally {
            }
        }
    }

    @Override // defpackage.InterfaceC1469Od
    public final boolean a() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    @Override // defpackage.InterfaceC1469Od
    public final void b(C9126ze2 c9126ze2) {
        ((C7284sH2) c9126ze2.O).m.m.post(new RunnableC3353ca(c9126ze2, 18));
    }

    @Override // defpackage.InterfaceC1469Od
    public final Set c() {
        return l() ? this.w : Collections.emptySet();
    }

    @Override // defpackage.InterfaceC1469Od
    public final void d(String str) {
        this.a = str;
        k();
    }

    @Override // defpackage.InterfaceC1469Od
    public final boolean f() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.InterfaceC1469Od
    public final C3605da0[] g() {
        C6583pT2 c6583pT2 = this.u;
        if (c6583pT2 == null) {
            return null;
        }
        return c6583pT2.O;
    }

    @Override // defpackage.InterfaceC1469Od
    public final void h() {
        if (!a() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // defpackage.InterfaceC1469Od
    public final void i(InterfaceC8413wo interfaceC8413wo) {
        this.i = interfaceC8413wo;
        v(2, null);
    }

    @Override // defpackage.InterfaceC1469Od
    public final String j() {
        return this.a;
    }

    @Override // defpackage.InterfaceC1469Od
    public final void k() {
        this.v.incrementAndGet();
        synchronized (this.k) {
            try {
                int size = this.k.size();
                for (int i = 0; i < size; i++) {
                    AbstractC4036fI2 abstractC4036fI2 = (AbstractC4036fI2) this.k.get(i);
                    synchronized (abstractC4036fI2) {
                        abstractC4036fI2.a = null;
                    }
                }
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        v(1, null);
    }

    @Override // defpackage.InterfaceC1469Od
    public boolean l() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC1469Od
    public final void m(InterfaceC8430ws0 interfaceC8430ws0, Set set) {
        Bundle p = p();
        String str = this.r;
        int i = C0247Cj0.a;
        Scope[] scopeArr = C2526Yh0.b0;
        Bundle bundle = new Bundle();
        int i2 = this.p;
        C3605da0[] c3605da0Arr = C2526Yh0.c0;
        C2526Yh0 c2526Yh0 = new C2526Yh0(6, i2, i, null, null, scopeArr, bundle, null, c3605da0Arr, c3605da0Arr, true, 0, false, str);
        c2526Yh0.Q = this.c.getPackageName();
        c2526Yh0.T = p;
        if (set != null) {
            c2526Yh0.S = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            Account account = this.x;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            c2526Yh0.U = account;
            if (interfaceC8430ws0 != 0) {
                c2526Yh0.R = ((AbstractC5785mH2) interfaceC8430ws0).b;
            }
        }
        c2526Yh0.V = y;
        c2526Yh0.W = o();
        if (this instanceof C3034bI2) {
            c2526Yh0.Z = true;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        C7038rI2 c7038rI2 = this.h;
                        if (c7038rI2 != null) {
                            c7038rI2.a(new AL2(this, this.v.get()), c2526Yh0);
                        }
                    } finally {
                    }
                }
            } catch (RemoteException | RuntimeException unused) {
                int i3 = this.v.get();
                C5809mN2 c5809mN2 = new C5809mN2(this, 8, null, null);
                AJ2 aj2 = this.e;
                aj2.sendMessage(aj2.obtainMessage(1, i3, -1, c5809mN2));
            }
        } catch (DeadObjectException unused2) {
            int i4 = this.v.get();
            AJ2 aj22 = this.e;
            aj22.sendMessage(aj22.obtainMessage(6, i4, 3));
        } catch (SecurityException e) {
            throw e;
        }
    }

    public abstract IInterface n(IBinder iBinder);

    public C3605da0[] o() {
        return y;
    }

    public Bundle p() {
        return new Bundle();
    }

    public final IInterface q() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!a()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.j;
                AbstractC8082vT2.l(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String r();

    public abstract String s();

    public boolean t() {
        return e() >= 211700000;
    }

    public final void v(int i, IInterface iInterface) {
        C4138fi0 c4138fi0;
        if ((i == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                if (i == 1) {
                    ServiceConnectionC8054vM2 serviceConnectionC8054vM2 = this.l;
                    if (serviceConnectionC8054vM2 != null) {
                        YY2 yy2 = this.d;
                        String str = this.b.a;
                        AbstractC8082vT2.k(str);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        yy2.a(str, serviceConnectionC8054vM2, this.b.b);
                        this.l = null;
                    }
                } else if (i == 2 || i == 3) {
                    ServiceConnectionC8054vM2 serviceConnectionC8054vM22 = this.l;
                    if (serviceConnectionC8054vM22 != null && (c4138fi0 = this.b) != null) {
                        String str2 = c4138fi0.a;
                        YY2 yy22 = this.d;
                        AbstractC8082vT2.k(str2);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        yy22.a(str2, serviceConnectionC8054vM22, this.b.b);
                        this.v.incrementAndGet();
                    }
                    ServiceConnectionC8054vM2 serviceConnectionC8054vM23 = new ServiceConnectionC8054vM2(this, this.v.get());
                    this.l = serviceConnectionC8054vM23;
                    String s = s();
                    boolean t = t();
                    this.b = new C4138fi0(s, t);
                    if (t && e() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.a)));
                    }
                    YY2 yy23 = this.d;
                    String str3 = this.b.a;
                    AbstractC8082vT2.k(str3);
                    this.b.getClass();
                    String str4 = this.q;
                    if (str4 == null) {
                        str4 = this.c.getClass().getName();
                    }
                    if (!yy23.b(new TW2(str3, this.b.b), serviceConnectionC8054vM23, str4)) {
                        String str5 = this.b.a;
                        int i2 = this.v.get();
                        C7312sO2 c7312sO2 = new C7312sO2(this, 16);
                        AJ2 aj2 = this.e;
                        aj2.sendMessage(aj2.obtainMessage(7, i2, -1, c7312sO2));
                    }
                } else if (i == 4) {
                    AbstractC8082vT2.k(iInterface);
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }
}
