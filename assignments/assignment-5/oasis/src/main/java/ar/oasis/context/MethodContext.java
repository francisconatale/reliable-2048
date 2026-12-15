package ar.oasis.context;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds Daikon invariants (object, pre, post) and resolved Java source context for one method.
 */
public class MethodContext {
    private final String className;
    private final String methodName;
    private final List<String> objectInvariants = new ArrayList<>();
    private final List<String> preInvariants = new ArrayList<>();
    private final List<String> postInvariants = new ArrayList<>();
    private Map<String, String> codeContext = new LinkedHashMap<>();

    public MethodContext(String className, String methodName) {
        this.className = className;
        this.methodName = methodName;
    }

    public String getClassName() {
        return className;
    }

    public String getMethodName() {
        return methodName;
    }

    public List<String> getObjectInvariants() {
        return objectInvariants;
    }

    public List<String> getPreInvariants() {
        return preInvariants;
    }

    public List<String> getPostInvariants() {
        return postInvariants;
    }

    public Map<String, String> getCodeContext() {
        return codeContext;
    }

    public void setCodeContext(Map<String, String> codeContext) {
        this.codeContext = codeContext;
    }
}
