podman-compose up -d

docker exec -it member-service-postgres psql -U postgres -d postgres

붙었더니 postgre 데이터베이스에 붙어 있다.
아래는 전체 데이터베이스 목록 보기와 현재 접속한 데이터 베이스 보기
\l
select current_database();

member-service 데이터 베이스 붙기
\c member-service

