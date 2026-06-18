CREATE SEQUENCE IF NOT EXISTS candidato_id_seq START WITH 10;
CREATE SEQUENCE IF NOT EXISTS voto_id_seq START WITH 11;
CREATE SEQUENCE IF NOT EXISTS partido_id_seq START WITH 6;

CREATE TABLE "candidato" (
  "id" integer PRIMARY KEY DEFAULT (nextval('candidato_id_seq')),
  "nombre" varchar,
  "apellido" varchar,
  "documento" varchar UNIQUE,
  "partido_id" integer,
  "cargo_id" integer,
  "ubicacion_id" integer,
  "activo" boolean DEFAULT true
);

CREATE TABLE "voto" (
  "id" integer PRIMARY KEY DEFAULT (nextval('voto_id_seq')),
  "candidato_id" integer,
  "fecha_hora" timestamp
);

CREATE TABLE "cargo" (
  "id" integer PRIMARY KEY,
  "nombre" varchar,
  "ambito" varchar
);

CREATE TABLE "partido" (
  "id" integer PRIMARY KEY DEFAULT (nextval('partido_id_seq')),
  "nombre" varchar,
  "siglas" varchar,
  "descripcion" varchar,
  "activo" boolean DEFAULT true
);

CREATE TABLE "municipio" (
  "id" integer PRIMARY KEY,
  "nombre" varchar,
  "departamento_id" integer
);

CREATE TABLE "departamento" (
  "id" integer PRIMARY KEY,
  "nombre" varchar
);

ALTER TABLE "candidato" ADD FOREIGN KEY ("partido_id") REFERENCES "partido" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "candidato" ADD FOREIGN KEY ("cargo_id") REFERENCES "cargo" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "candidato" ADD FOREIGN KEY ("ubicacion_id") REFERENCES "municipio" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "voto" ADD FOREIGN KEY ("candidato_id") REFERENCES "candidato" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "municipio" ADD FOREIGN KEY ("departamento_id") REFERENCES "departamento" ("id") DEFERRABLE INITIALLY IMMEDIATE;
