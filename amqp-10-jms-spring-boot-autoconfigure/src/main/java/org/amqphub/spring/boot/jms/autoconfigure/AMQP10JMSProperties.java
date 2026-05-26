/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.amqphub.spring.boot.jms.autoconfigure;

import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

/**
 * Configuration properties for the AMQP 1.0 JMS client
 */
@ConfigurationProperties(prefix = "amqphub.amqp10jms")
public class AMQP10JMSProperties {

    /**
     * The URL of the remote peer the AMQP client should connect to.
     */
    private String remoteUrl = "amqp://localhost:5672";

    /**
     * AMQP broker user name.
     */
    private String username;

    /**
     * Login password of the AMQP broker.
     */
    private String password;

    /**
     * JMS clientID to use for connections. A clientID can only be used by one Connection at a time, so setting it
     * will restrict the ConnectionFactory to creating a single open Connection at a time.
     */
    private String clientId;

    /**
     * Whether the client only checks its local message buffer when using receive calls with a timeout.
     */
    private boolean receiveLocalOnly = false;

    /**
     * Whether the client only checks its local message buffer when using receiveNoWait calls.
     */
    private boolean receiveNoWaitLocalOnly = false;

    @NestedConfigurationProperty
    private final DeserializationPolicy deserializationPolicy = new DeserializationPolicy();

    @NestedConfigurationProperty
    private final AMQP10JMSJmsPoolConnectionFactoryProperties pool = new AMQP10JMSJmsPoolConnectionFactoryProperties();

    public String getRemoteUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemoteUrl(String remoteUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUsername(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPassword(String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClientId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClientId(String clientId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReceiveLocalOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReceiveLocalOnly(boolean receiveLocalOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReceiveNoWaitLocalOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReceiveNoWaitLocalOnly(boolean receiveNoWaitLocalOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DeserializationPolicy getDeserializationPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP10JMSJmsPoolConnectionFactoryProperties getPool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class DeserializationPolicy {

        /**
         * Allow-list of classes or packages.
         */
        private List<String> allowList;

        /**
         * Deny-list of classes or packages. Deny-List overrides the Allow-list, entries that could match both are
         * counted as denied.
         */
        private List<String> denyList;

        public List<String> getAllowList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setAllowList(List<String> allowList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getDenyList() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDenyList(List<String> denyList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
