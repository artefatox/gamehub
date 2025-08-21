CREATE TABLE public.games (
	id int8 NOT NULL,
	title varchar(100) NOT NULL,
	category int4 NOT NULL,
	developer varchar(100) NOT NULL,
	release_date date NOT NULL,
	created_at timestamp(6) NOT NULL,
	updated_at timestamp(6) NOT NULL,
	CONSTRAINT games_pkey PRIMARY KEY (id)
);

CREATE SEQUENCE public.games_seq
	INCREMENT BY 50
	MINVALUE 1
	MAXVALUE 9223372036854775807
	START 1
	CACHE 1
	NO CYCLE;