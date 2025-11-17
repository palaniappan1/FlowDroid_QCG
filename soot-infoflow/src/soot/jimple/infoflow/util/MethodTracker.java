package soot.jimple.infoflow.util;

import soot.SootMethod;

import java.util.concurrent.ConcurrentHashMap;

public class MethodTracker {
    public final ConcurrentHashMap<SootMethod, MethodStats> methodStatsMap = new ConcurrentHashMap<>();


    private MethodTracker() {
        // private constructor to prevent instantiation
    }

    // === Singleton Holder ===
    private static class Holder {
        private static final MethodTracker INSTANCE = new MethodTracker();
    }

    // === Public Accessor ===
    @SuppressWarnings("unchecked")
    public static <T extends SootMethod> MethodTracker getInstance() {
        return Holder.INSTANCE;
    }

    public MethodStats getOrregisterMethod(SootMethod sootMethod) {
        return methodStatsMap.computeIfAbsent(
                sootMethod, m -> {
//                    System.out.println("Creating method stats for: " + methodInstance.getMethodSignature());
                    return new MethodStats(sootMethod.getName(), sootMethod.hasActiveBody()? sootMethod.getActiveBody().getUnits().size() : 0, sootMethod.getSignature());
                }
        );

    }

    public MethodStats getStats(SootMethod sootMethod) {
        return methodStatsMap.get(sootMethod);
    }
}