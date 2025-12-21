/*****************************************************************************************
 *
 * Copyright 2019 Gregory Brown. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on
 * an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations under the License.
 *
 *****************************************************************************************
 */

package com.gabstudios.manager.impl;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.gabstudios.manager.Manageable;
import com.gabstudios.manager.ManageableExistsException;
import com.gabstudios.manager.Manager;

/**
 * Test class for the <code>Manager</code>
 *
 * @author Gregory Brown (sysdevone)
 */
public class ManagerImplNegativeTest {

    Manager<MockManageableImpl> _manager;

    @BeforeEach
    public void setup() {
        this._manager = new ManagerImpl<MockManageableImpl>();
    }

    @Test
    public void testManageableExists() {
        Assertions.assertTrue(this._manager != null);
        final String className = "com.gabstudios.manager.impl.MockManageableImpl";
        try {
            Manageable child = this._manager.create(MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(className.equals(child.getKey()));

            child = this._manager.create(MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(className.equals(child.getKey()));

            Assertions.fail();

        } catch (final ManageableExistsException e) {
            Assertions.assertTrue(true);
        }
    }

}
