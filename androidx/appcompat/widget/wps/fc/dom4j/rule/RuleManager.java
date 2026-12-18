package androidx.appcompat.widget.wps.fc.dom4j.rule;

import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.rule.pattern.NodeTypePattern;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class RuleManager {
    private int appearenceCount;
    private HashMap modes = new HashMap();
    private Action valueOfAction;

    public void addDefaultRule(Mode mode, Pattern pattern, Action action) {
        mode.addRule(createDefaultRule(pattern, action));
    }

    public void addDefaultRules(final Mode mode) {
        Action action = new Action() { // from class: androidx.appcompat.widget.wps.fc.dom4j.rule.RuleManager.1
            @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Action
            public void run(Node node) {
                if (node instanceof Element) {
                    mode.applyTemplates((Element) node);
                } else if (node instanceof Document) {
                    mode.applyTemplates((Document) node);
                }
            }
        };
        Action valueOfAction = getValueOfAction();
        addDefaultRule(mode, NodeTypePattern.ANY_DOCUMENT, action);
        addDefaultRule(mode, NodeTypePattern.ANY_ELEMENT, action);
        if (valueOfAction != null) {
            addDefaultRule(mode, NodeTypePattern.ANY_ATTRIBUTE, valueOfAction);
            addDefaultRule(mode, NodeTypePattern.ANY_TEXT, valueOfAction);
        }
    }

    public void addRule(Rule rule) {
        int i10 = this.appearenceCount + 1;
        this.appearenceCount = i10;
        rule.setAppearenceCount(i10);
        Mode mode = getMode(rule.getMode());
        Rule[] unionRules = rule.getUnionRules();
        if (unionRules == null) {
            mode.addRule(rule);
            return;
        }
        for (Rule rule2 : unionRules) {
            mode.addRule(rule2);
        }
    }

    public void clear() {
        this.modes.clear();
        this.appearenceCount = 0;
    }

    public Rule createDefaultRule(Pattern pattern, Action action) {
        Rule rule = new Rule(pattern, action);
        rule.setImportPrecedence(-1);
        return rule;
    }

    public Mode createMode() {
        Mode mode = new Mode();
        addDefaultRules(mode);
        return mode;
    }

    public Rule getMatchingRule(String str, Node node) {
        Mode mode = (Mode) this.modes.get(str);
        if (mode != null) {
            return mode.getMatchingRule(node);
        }
        System.out.println("Warning: No Mode for mode: " + mode);
        return null;
    }

    public Mode getMode(String str) {
        Mode mode = (Mode) this.modes.get(str);
        if (mode != null) {
            return mode;
        }
        Mode modeCreateMode = createMode();
        this.modes.put(str, modeCreateMode);
        return modeCreateMode;
    }

    public Action getValueOfAction() {
        return this.valueOfAction;
    }

    public void removeRule(Rule rule) {
        Mode mode = getMode(rule.getMode());
        Rule[] unionRules = rule.getUnionRules();
        if (unionRules == null) {
            mode.removeRule(rule);
            return;
        }
        for (Rule rule2 : unionRules) {
            mode.removeRule(rule2);
        }
    }

    public void setValueOfAction(Action action) {
        this.valueOfAction = action;
    }
}
