public String generateToken(String email){
         Map<String ,Object> claims = new HashMap<>();

        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+20*24*60*60*1000))
                .signWith(Keys.hmacShaKeyFor(Key.getBytes()),Jwts.SIG.HS256)
                .compact();

    }

    public Claims extractAllClaims(String token){
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(Key.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }