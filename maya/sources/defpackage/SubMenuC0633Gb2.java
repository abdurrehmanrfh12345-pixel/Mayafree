package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: Gb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SubMenuC0633Gb2 extends P81 implements SubMenu {
    public final P81 v;
    public final U81 w;

    public SubMenuC0633Gb2(Context context, P81 p81, U81 u81) {
        super(context);
        this.v = p81;
        this.w = u81;
    }

    @Override // defpackage.P81
    public final boolean d(U81 u81) {
        return this.v.d(u81);
    }

    @Override // defpackage.P81
    public final boolean e(P81 p81, MenuItem menuItem) {
        super.e(p81, menuItem);
        return this.v.e(p81, menuItem);
    }

    @Override // defpackage.P81
    public final boolean f(U81 u81) {
        return this.v.f(u81);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.w;
    }

    @Override // defpackage.P81
    public final P81 j() {
        return this.v.j();
    }

    @Override // defpackage.P81
    public final boolean l() {
        return this.v.l();
    }

    @Override // defpackage.P81
    public final boolean m() {
        return this.v.m();
    }

    @Override // defpackage.P81
    public final boolean n() {
        return this.v.n();
    }

    @Override // defpackage.P81, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.v.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.w.setIcon(drawable);
        return this;
    }

    @Override // defpackage.P81, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.v.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        q(0, null, i, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        q(i, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.w.setIcon(i);
        return this;
    }
}
