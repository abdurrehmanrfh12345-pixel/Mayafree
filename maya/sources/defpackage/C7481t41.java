package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: t41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7481t41 implements InterfaceC3694dw2 {
    public final /* synthetic */ InterfaceC3694dw2 a;
    public final /* synthetic */ InterfaceC3694dw2 b;
    public final /* synthetic */ U41 c;
    public final /* synthetic */ C8741y7 d;

    public C7481t41(C8731y41 c8731y41, U41 u41, C8741y7 c8741y7) {
        this.b = c8731y41;
        this.c = u41;
        this.d = c8741y7;
        this.a = c8731y41;
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void b(String str, String str2, JSONObject jSONObject) {
        this.a.b(str, str2, jSONObject);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void c(byte[] bArr) {
        this.a.c(bArr);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void d(long j) {
        this.a.d(j);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void e(long j, long j2) {
        this.a.e(j, j2);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void f(String str) {
        this.a.f(str);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void g(long j) {
        this.a.g(j);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void h() {
        this.a.h();
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void i(String str) {
        this.a.i(str);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void j() {
        U41 u41 = this.c;
        C1552Ox2 c1552Ox2 = u41.e0;
        C8731y41 c8731y41 = (C8731y41) this.b;
        C8741y7 c8741y7 = this.d;
        if (c1552Ox2.Q(new C6732q41(u41, c8731y41, c8741y7, 1))) {
            return;
        }
        u41.e0.A(new C6482p41(c8731y41, c8741y7, 2));
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void k() {
        this.a.k();
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void l(String str, List list, boolean z) {
        this.a.l(str, list, z);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void m(String str) {
        this.a.m(str);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void n(int i, long j, String str, boolean z) {
        this.a.n(i, j, str, z);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void o(String str) {
        this.a.o(str);
    }
}
