Cookie[] cookies = request.getCookies();
if (cookies != null) {
        for (Cookie cookie : cookies) {
                if (cookie.getName().equals("entrypasstoken")) {
                token = cookie.getValue();
                break;
                }
        }
}

if (token != null) {
        user = usersTableRepository.findById(jwtservice.getEmail(token)).orElse(null);
}

if (token != null && user != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        if (jwtservice.validateToken(token, user.getEmail())) {
                User user1 = (User) entryService.loadUserByUsername(user.getEmail());
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(user1, null, user1.getAuthorities());
                usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);


        }
}