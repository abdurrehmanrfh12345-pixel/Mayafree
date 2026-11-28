package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: ia1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4860ia1 {
    public static final C6534pH1 a = new C6534pH1("(^| )(awaaz|awaz|aawaz|aawaaz|avaaz|aavaj|aavaz|voice|vois|voyas)( |$)");
    public static final C6534pH1 b = new C6534pH1("(^| )(naam|nam|name)( |$)");
    public static final C6534pH1 c = new C6534pH1("(awaaz|awaz|aawaz|aawaaz|avaaz|aavaj|aavaz|voice|vois|voyas)[a-z0-9 ]{0,40} (nahi|nahin|naheen|nhi) (badal|change kar|chenj kar) (sakti|sakta|sakte|paungi|paaungi|paunga|paati|pata)|(nahi|nahin|naheen|nhi) (badal|change kar|chenj kar) (sakti|sakta|sakte|paungi|paaungi|paunga|paati|pata)[a-z0-9 ]{0,30} (awaaz|awaz|aawaz|aawaaz|avaaz|aavaj|aavaz|voice|vois|voyas)");
    public static final C6534pH1 d = new C6534pH1("settings? (me|mein|mai|men|se|par|pe|ke|ka|khol|open)|seting");
    public static final C6534pH1 e = new C6534pH1("(^| )(friday|venom|jarvis)( |$)[a-z0-9 ]{0,80}(bula|switch|try|awaaz|voice|chahiye)|persona switch|switch persona");
    public static final C6534pH1 f = new C6534pH1("(^| )(ab|aaj|abse) se (main|mai|mera|mujhe|aap mujhe|tum mujhe|sirf)( |$)|mujhe [a-z0-9 ]{0,24}(bula sakte|bula sakti|bulao|bula lo|bulana|bulaiye)|khud ko [a-z0-9]+ samajh|khud ko [a-z0-9]+ samjh|(naam|nam|name) (save|yaad|rakh liya|badal diya|change kar diya)");
    public static final C6534pH1 g = new C6534pH1("(naam|nam|name)[a-z0-9 ]{0,30} (nahi|nahin|naheen|nhi) (badal|change kar|chenj kar) (sakti|sakta|sakte|paungi|paaungi|paunga|paati|pata)|(nahi|nahin|naheen|nhi) (badal|change kar|chenj kar) (sakti|sakta|sakte|paungi|paaungi|paunga|paati|pata)[a-z0-9 ]{0,20} (naam|nam|name)|(naam|nam|name) (to |toh )?(maya|friday|venom|jarvis) hi (hai|rahega|rahegi|rahunga|rahungi)|hamesha (maya|friday|venom|jarvis) hi (rahungi|rahunga|hoon)");
    public static final Set h = AbstractC7835uU1.h("tap_element", "tap_text", "type_text", "read_screen_elements", "run_agent_task", "run_mission", "termux_run", "install_apk", "termux_get_app", "install_skill");
    public static final Set i = AbstractC7835uU1.h("apk", "epeeke", "termux", "tarmaks", "taramaks", "termaks", "pkg", "package", "paikej", "python", "paithan", "paithon", "linux", "kali", "ubuntu", "skill", "skil", "skills", "github", "repo", "website", "vebasait", "video", "veediyo", "vidiyo", "gana", "gaana", "gane", "gaane", "song", "songs", "photo", "foto", "movie", "moovee", "film", "pdf", "file", "fail", "reel", "reels", "wallpaper", "ringtone", "status", "update", "apadet", "rom", "bana", "banao", "banana", "model");
    public static final Set j = AbstractC7835uU1.h("apk", "termux", "github", "repo", "repository", "skill", "fdroid", "droid", "website", "zip");
    public static final List k = TK.m("uninst", "aninst", "ninstol", "nainst", "unist");
    public static final C6534pH1 l = new C6534pH1("(install|instal|instol|inastol|download|daunalod|daunlod)[a-z]* (to |toh |main |mai |khud |directly |seedhe |seedha |kar |karne |karna ){0,3}(nahi|nahin|naheen|nhi) (kar|karne|ho|de)|(nahi|nahin|naheen|nhi) (kar )?(sakti|sakta|paungi|paaungi|paati)[^.!?]{0,40}(install|instal|instol|inastol|download|daunalod|daunlod)[a-z]*|(aap|tum|aapko|tumhe|tumhein|tumko|khud)[^.!?]{0,60}(install|instal|instol|inastol|download|daunalod|daunlod)[a-z]*[^.!?]{0,20}(kar lo|karlo|kar lijiye|kar lena|kar sakte|karna padega|karna hoga)|install (button |batan )?(par |pe |ko )?(tap|daba|dabaa|click)[a-z]* (kar )?(do|dijiye|dena|lo|sakte|dein)");
    public static final C6534pH1 m = new C6534pH1("licen[cs]e|laisens|free mode|free version|free plan|pro max|upgrade|pehcha+n nahi|voice guardian");
}
