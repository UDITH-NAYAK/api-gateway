package com.udith_nayak.apigateway.core;

import com.udith_nayak.apigateway.route.Route;
import org.apache.logging.log4j.CloseableThreadContext;


public final class GatewayContext {
    public static final String KEY = "gateway.ctx";
    Route route;              // set by RouteFilter
//    Principal principal;      // set by AuthFilter (null for public routes)
    CloseableThreadContext.Instance target;          // set by ProxyFilter
    long startNanos = System.nanoTime();
    int attempts;             // upstream attempts made
    String rejectionReason;   // set on rejection, used by logs and metrics
    String requestId;

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public CloseableThreadContext.Instance getTarget() {
        return target;
    }

    public void setTarget(CloseableThreadContext.Instance target) {
        this.target = target;
    }

    public long getStartNanos() {
        return startNanos;
    }

    public void setStartNanos(long startNanos) {
        this.startNanos = startNanos;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

}
