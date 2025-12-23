/*****************************************************************************************
 *
 * Copyright 2019-2025 Gregory Brown. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 *
 *****************************************************************************************
 */

package com.gabstudios.manager.impl;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.gabstudios.manager.Manageable;
import com.gabstudios.manager.ManageableExistsException;
import com.gabstudios.manager.Manager;
import com.gabstudios.manager.ManagerClosedException;

/**
 * Test class for the <code>Manager</code>
 *
 * @author G Brown
 */
public class ManageableImplTest {

    Manager<ManageableImpl> _manager;

    @BeforeEach
    public void setup() {
        this._manager = new ManagerImpl<>();
    }

    @Test
    public void testGetParent() {
        Assertions.assertTrue(this._manager != null);
        try {
            final Manageable child = this._manager.create(ManageableImpl.class);
            Assertions.assertTrue(child.getParent().equals(this._manager));

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testToString() {
        Assertions.assertTrue(this._manager != null);
        try {
            final Manageable child = this._manager.create(ManageableImpl.class);
            Assertions.assertTrue(child.toString() != null);

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testHashcode() {
        Assertions.assertTrue(this._manager != null);
        try {
            final Manageable child = this._manager.create(ManageableImpl.class);
            Assertions.assertTrue(child.hashCode() != 0);

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testEquals() {
        Assertions.assertTrue(this._manager != null);
        final String className = "com.gabstudios.manager.impl.ManageableImpl";
        try {
            final Manageable child = this._manager.create(ManageableImpl.class);
            Assertions.assertTrue(child != null);

            ManageableImpl manageable = new ManageableImpl();
            manageable.initialize(this._manager, className);
            Assertions.assertTrue(child.equals(manageable));

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testEquals2() {
        Assertions.assertTrue(this._manager != null);
        final String className = "com.gabstudios.manager.impl.ManageableImpl";
        try {
            final Manageable child = this._manager.create(ManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child.equals(child));

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testClose() {
        Assertions.assertTrue(this._manager != null);
        final String className = "com.gabstudios.manager.impl.ManageableImpl";
        try {
            final Manageable child = this._manager.create(ManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(className.equals(child.getKey()));

            child.close();
            Assertions.assertTrue(this._manager.getChildCount() == 0);

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }
    }

    @Test
    public void testInitializeAndCloseBehavior() {
        final Manager<ManageableImpl> manager = new ManagerImpl<>();
        final ManageableImpl child = new ManageableImpl();

        // positive initialize
        child.initialize(manager, "k1");
        Assertions.assertEquals("k1", child.getKey());
        Assertions.assertEquals(manager.getClass(), child.getParent().getClass());
        Assertions.assertNotNull(child.toString());

        // close and validate negative behavior
        child.close();
        // toString should not NPE
        Assertions.assertNotNull(child.toString());

        // getParent should throw after close
        Assertions.assertThrows(ManagerClosedException.class, () -> child.getParent());
    }

    @Test
    public void testInitializeInvalidArguments() {
        final Manager<ManageableImpl> manager = new ManagerImpl<>();
        final ManageableImpl child = new ManageableImpl();

        Assertions.assertThrows(IllegalArgumentException.class, () -> child.initialize(null, "k"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> child.initialize(manager, null));
        Assertions.assertThrows(IllegalArgumentException.class, () -> child.initialize(manager, ""));
    }

}
