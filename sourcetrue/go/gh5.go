for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			reg := &httpmock.Registry{}
			defer reg.Verify(t)
			client := newTestClient(reg)

			reg.Register(httpmock.MatchAny, httpmock.StatusStringResponse(200, "{}"))

			resp, err := client.Request(tt.hostname, http.MethodGet, tt.path, nil)
			require.NoError(t, err)
			defer resp.Body.Close()

			assert.Equal(t, tt.wantHostname, reg.Requests[0].URL.Hostname())
			assert.Equal(t, tt.wantPath, reg.Requests[0].URL.Path)
		})
	}