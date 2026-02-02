/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  SUCHIT
 * Created: 30-Jan-2026
 */

-- Insert Default Roles
INSERT INTO roles (name) VALUES ('ADMIN') ON CONFLICT DO NOTHING;
INSERT INTO roles (name) VALUES ('USER') ON CONFLICT DO NOTHING;

-- Insert Permissions
INSERT INTO permissions (name) VALUES ('USER_READ') ON CONFLICT DO NOTHING;
INSERT INTO permissions (name) VALUES ('USER_WRITE') ON CONFLICT DO NOTHING;
INSERT INTO permissions (name) VALUES ('USER_DELETE') ON CONFLICT DO NOTHING;
INSERT INTO permissions (name) VALUES ('ADMIN_READ') ON CONFLICT DO NOTHING;
INSERT INTO permissions (name) VALUES ('ADMIN_WRITE') ON CONFLICT DO NOTHING;
INSERT INTO permissions (name) VALUES ('ADMIN_DELETE') ON CONFLICT DO NOTHING;

-- Assign Permissions to Roles
INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'ADMIN' ON CONFLICT DO NOTHING;

INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'USER' AND p.name = 'USER_READ' ON CONFLICT DO NOTHING;
