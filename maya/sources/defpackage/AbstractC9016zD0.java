package defpackage;

import java.util.Set;

/* renamed from: zD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9016zD0 {
    public static final Set a = AbstractC7835uU1.h("schedule_task", "add_reminder", "set_alarm", "set_timer", "cancel_scheduled_task", "list_scheduled_tasks", "list_reminders", "complete_reminder", "cancel_alarm", "cancel_timer", "create_calendar_event", "add_todoist_task");
    public static final C6534pH1 b = new C6534pH1("\\b(\\d+|ek|do|teen|char|paanch|panch|chhe|saat|aath|nau|das|aadha|aadhe|dedh|dhai|one|two|three|four|five|six|seven|eight|nine|ten|half|kuch|thodi)\\s*(aur\\s+)?(second|sec|minute|minat|mint|min|ghante|ghanta|ghnte|hour|hours|din|day|days)s?\\s*(ke\\s+|k\\s+)?(baad|bad|me|mein|later)\\b|\\b\\d{1,2}(:\\d{2})?\\s*(baje|bje|pm|am)\\b|\\b(ek|do|teen|char|paanch|panch|chhe|saat|aath|nau|das|gyarah|barah|saadhe \\w+|sawa \\w+|paune \\w+)\\s+(baje|bje)\\b|\\bhar\\s+(\\w+\\s+)?(second|minute|min|ghante|ghanta|hour|din|roz|subah|shaam|raat)\\b|\\b(kal|parso|tomorrow|tonight|aaj raat|aaj shaam|subah|shaam ko|raat ko|dopahar ko)\\b|\\bin\\s+(\\d+|a|an|one|two|three|five|ten|half)\\s+(second|minute|min|hour)s?\\b|\\bevery\\s+(\\d+\\s+)?(minute|min|hour|day|morning|evening|night)s?\\b|\\bthodi der (me|mein|baad|bad)\\b");
    public static final C6534pH1 c = new C6534pH1("\\b(bata|bol|bhej|daal|dal|kar|laga|chala|baja|khol|band kar|suna|puch|pooch|dikha|utha|jaga|yaad dila|yad dila|message kar|call kar|phone kar|check kar)\\s*(ke\\s+)?(dena|dijiye|dijiyega|dio|de|do|den)\\b|\\b(batana|bolna|bhejna|dilana|uthana|jagana|sunana|poochna|puchna|karna|lagana|chalana)\\b|\\b(remind|tell|send|message|text|call|wake|ping|notify|ask|play|turn (on|off)|switch (on|off))\\b");
    public static final C6534pH1 d = new C6534pH1("\\b(main|mai|mein|hum)\\s+(\\w+\\s+){0,3}(dunga|doonga|lunga|karunga|aata|aunga|jaunga|bhejunga|bolunga)\\b");
}
